package com.nt.dao;

import com.nt.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.nt.util.LedgerUtil;

public class AuditDAO {
    public static void addEntry(Integer actorId, String action, Integer targetId) throws Exception {
        String prev = getLatestHash();
        String time = new Timestamp(System.currentTimeMillis()).toString();
        String h = LedgerUtil.computeHash(prev, actorId == null ? "0" : actorId.toString(), action, targetId==null?"0":targetId.toString(), time);
        String sql = "INSERT INTO audit_ledger (actor_id,action,target_id,prev_hash,tx_hash) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (actorId == null) ps.setNull(1, Types.INTEGER); else ps.setInt(1, actorId);
            ps.setString(2, action);
            if (targetId == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, targetId);
            ps.setString(4, prev);
            ps.setString(5, h);
            ps.executeUpdate();
        }
    }

    public static String getLatestHash() throws Exception {
        String sql = "SELECT tx_hash FROM audit_ledger ORDER BY id DESC LIMIT 1";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getString(1);
        }
        return "0";
    }

    public static List<String[]> allEntries() throws Exception {
        String sql = "SELECT id,actor_id,action,target_id,tx_time,prev_hash,tx_hash FROM audit_ledger ORDER BY id ASC";
        List<String[]> rows = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new String[] {
                    String.valueOf(rs.getInt("id")),
                    rs.getString("actor_id"),
                    rs.getString("action"),
                    rs.getString("target_id"),
                    rs.getString("tx_time"),
                    rs.getString("prev_hash"),
                    rs.getString("tx_hash")
                });
            }
        }
        return rows;
    }
}
