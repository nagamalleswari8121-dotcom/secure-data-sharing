package com.nt.dao;

import com.nt.model.User;
import com.nt.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public static int createUser(User u) throws Exception {
        String sql = "INSERT INTO users (username,email,password,public_key,private_key_encrypted) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());
            ps.setString(4, u.getPublicKey());
            ps.setString(5, u.getPrivateKeyEncrypted());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }


    public static User findByUsername(String username) throws Exception {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setEmail(rs.getString("email"));
                    u.setPasswordHash(rs.getString("password"));
                    u.setPublicKey(rs.getString("public_key"));
                    u.setPrivateKeyEncrypted(rs.getString("private_key_encrypted"));
                    return u;
                }
            }
        }
        return null;
    }

   
    public static User findById(int id) throws Exception {
        String sql = "SELECT * FROM users WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setEmail(rs.getString("email"));
                    u.setPasswordHash(rs.getString("password"));
                    u.setPublicKey(rs.getString("public_key"));
                    u.setPrivateKeyEncrypted(rs.getString("private_key_encrypted"));
                    return u;
                }
            }
        }
        return null;
    }

    
    public static List<User> findAll() throws Exception {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setPasswordHash(rs.getString("password"));
                u.setPublicKey(rs.getString("public_key"));
                u.setPrivateKeyEncrypted(rs.getString("private_key_encrypted"));
                list.add(u);
            }
        }
        return list;
    }

   
    public static boolean isApproved(int userId) throws Exception {
        String sql = "SELECT approved FROM users WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBoolean("approved");
            }
        }
        return false;
    }

   
    public static void setApproved(int userId, boolean approved) throws Exception {
        String sql = "UPDATE users SET approved=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, approved);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

   
    public static void updatePrivateKey(int userId, String encryptedPrivateKey) throws Exception {
        String sql = "UPDATE users SET private_key_encrypted=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, encryptedPrivateKey);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
}
