package com.nt.main;

import com.nt.util.DBConnection;
import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/download")
public class NewClass extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int docId = Integer.parseInt(request.getParameter("id"));

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT filename, encrypted_data FROM documents WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, docId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String filename = rs.getString("filename");
                Blob blob = rs.getBlob("encrypted_data");

                response.setContentType("application/octet-stream");
                response.setHeader("Content-Disposition",
                        "attachment; filename=\"" + filename + "\"");

                InputStream in = blob.getBinaryStream();
                OutputStream out = response.getOutputStream();

                byte[] buffer = new byte[4096];
                int bytesRead;

                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }

                in.close();
                out.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}