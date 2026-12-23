package com.nt.dao;

import com.nt.model.Document;
import com.nt.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentDAO {

    public static int saveDocument(Document d) throws Exception {
      String sql = "INSERT INTO documents (owner_id, title, encrypted_data, iv, aes_key_wrapped, filename) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, d.getOwnerId());
            ps.setString(2, d.getTitle());
            ps.setBytes(3, d.getEncryptedData());
            ps.setBytes(4, d.getIv());
            ps.setString(5, d.getAesKeyWrapped());
            ps.setString(6, d.getFilename());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public static Document findById(int id) throws Exception {
        String sql = "SELECT * FROM documents WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Document d = new Document();
                    d.setId(rs.getInt("id"));
                    d.setOwnerId(rs.getInt("owner_id"));
                    d.setTitle(rs.getString("title"));
                    d.setEncryptedData(rs.getBytes("encrypted_data"));
                    d.setIv(rs.getBytes("iv"));
                    d.setAesKeyWrapped(rs.getString("aes_key_wrapped"));
                    d.setCreatedAt(rs.getTimestamp("created_at"));
                    d.setFilename(rs.getString("filename"));
                    return d;
                }
            }
        }
        return null;
    }

    public static List<Document> findByOwner(int ownerId) throws Exception {
        String sql = "SELECT * FROM documents WHERE owner_id=?";
        List<Document> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Document d = new Document();
                    d.setId(rs.getInt("id"));
                    d.setOwnerId(rs.getInt("owner_id"));
                    d.setTitle(rs.getString("title"));
                    d.setEncryptedData(rs.getBytes("encrypted_data"));
                    d.setIv(rs.getBytes("iv"));
                    d.setAesKeyWrapped(rs.getString("aes_key_wrapped"));
                    d.setCreatedAt(rs.getTimestamp("created_at"));
                    d.setFilename(rs.getString("filename"));
                    list.add(d);
                }
            }
        }
        return list;
    }

    public static void saveShare(int documentId, int fromUserId, int toUserId, String rewrappedKey) throws Exception {
        String sql = "INSERT INTO shares (document_id,from_user_id,to_user_id,rewrapped_key) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, documentId);
            ps.setInt(2, fromUserId);
            ps.setInt(3, toUserId);
            ps.setString(4, rewrappedKey);
            ps.executeUpdate();
        }
    }
    public static List<Document> findAllDocs() throws Exception {
    String sql = "SELECT * FROM documents ORDER BY created_at DESC";
    List<Document> list = new ArrayList<>();
    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Document d = new Document();
            d.setId(rs.getInt("id"));
            d.setOwnerId(rs.getInt("owner_id"));
            d.setTitle(rs.getString("title"));
            d.setEncryptedData(rs.getBytes("encrypted_data"));
            d.setIv(rs.getBytes("iv"));
            d.setAesKeyWrapped(rs.getString("aes_key_wrapped"));
            d.setCreatedAt(rs.getTimestamp("created_at"));
            d.setFilename(rs.getString("filename"));
            list.add(d);
        }
    }
    return list;
}


    public static String getRewrappedKeyForUser(int docId, int toUserId) throws Exception {
        String sql = "SELECT rewrapped_key FROM shares WHERE document_id=? AND to_user_id=? ORDER BY id DESC LIMIT 1";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, docId);
            ps.setInt(2, toUserId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("rewrapped_key");
                }
            }
        }
        return null;
    }
}
