//package com.nt.main;
//
//import com.nt.util.DBConnection;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.*;
//import java.sql.*;
//
//@WebServlet("/DownloadServlet1")
//public class DownloadServlet1 extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        HttpSession session = req.getSession(false);
//        if (session == null || session.getAttribute("userId") == null) {
//            resp.sendRedirect("login.jsp");
//            return;
//        }
//
//        int userId = (Integer) session.getAttribute("userId");
//        int docId = Integer.parseInt(req.getParameter("docId"));
//        String mode = req.getParameter("mode");  // decrypt or encrypted
//
//        try (Connection con = DBConnection.getConnection()) {
//
//            // 🔐 SECURITY CHECK
//            String sql =
//                "SELECT d.filename, d.encrypted_data " +
//                "FROM shares s " +
//                "JOIN documents d ON s.document_id = d.id " +
//                "WHERE s.to_user_id=? AND d.id=?";
//
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setInt(1, userId);
//            ps.setInt(2, docId);
//
//            ResultSet rs = ps.executeQuery();
//
//            if (!rs.next()) {
//                resp.getWriter().println("Unauthorized Access!");
//                return;
//            }
//
//            String filename = rs.getString("filename");
//            Blob blob = rs.getBlob("encrypted_data");
//
//            resp.setContentType("application/octet-stream");
//            resp.setHeader("Content-Disposition",
//                    "attachment; filename=\"" + filename + "\"");
//
//            InputStream in = blob.getBinaryStream();
//            OutputStream out = resp.getOutputStream();
//
//            byte[] buffer = new byte[4096];
//            int bytesRead;
//
//            while ((bytesRead = in.read(buffer)) != -1) {
//                out.write(buffer, 0, bytesRead);
//            }
//
//            in.close();
//            out.close();
//
//        } catch (Exception e) {
//            throw new ServletException(e);
//        }
//    }
//}
package com.nt.main;

import com.nt.util.DBConnection;
import com.nt.util.CryptoUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.security.PrivateKey;
import javax.crypto.SecretKey;

@WebServlet("/DownloadServlet1")
public class DownloadServlet1 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        String password = (String) session.getAttribute("password");
        int docId = Integer.parseInt(req.getParameter("docId"));
        String mode = req.getParameter("mode");

        try (Connection con = DBConnection.getConnection()) {

            // 🔐 Fetch encrypted data + rewrapped AES key
            String sql =
                "SELECT d.filename, d.encrypted_data, d.iv, s.rewrapped_key, u.private_key_encrypted " +
                "FROM shares s " +
                "JOIN documents d ON s.document_id = d.id " +
                "JOIN users u ON u.id = s.to_user_id " +
                "WHERE s.to_user_id=? AND d.id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, docId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                resp.getWriter().println("Unauthorized Access!");
                return;
            }

            String filename = rs.getString("filename");
            Blob encryptedBlob = rs.getBlob("encrypted_data");
            byte[] encryptedData = encryptedBlob.getBytes(1, (int) encryptedBlob.length());
            byte[] iv = rs.getBytes("iv");

            String rewrappedKey = rs.getString("rewrapped_key");
            String encryptedPrivateKey = rs.getString("private_key_encrypted");

            byte[] finalData;

            if ("decrypt".equalsIgnoreCase(mode)) {

                // 1️⃣ Decrypt private key using password
                PrivateKey privateKey =
                        CryptoUtil.decryptPrivateKeyWithPassword(encryptedPrivateKey, password);

                // 2️⃣ Unwrap AES key using private key
                SecretKey aesKey =
                        CryptoUtil.unwrapKey(rewrappedKey, privateKey);

                // 3️⃣ Decrypt file using AES
                finalData =
                        CryptoUtil.decryptAES(encryptedData, aesKey, iv);

            } else {
                // encrypted mode
                finalData = encryptedData;
            }

            // Send file to browser
            resp.setContentType("application/octet-stream");
            resp.setHeader("Content-Disposition",
                    "attachment; filename=\"" + filename + "\"");

            OutputStream out = resp.getOutputStream();
            out.write(finalData);
            out.flush();
            out.close();

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}