//package com.nt.main;
//
//import com.nt.model.ReceivedFile;
//import com.nt.util.DBConnection;
//import java.io.IOException;
//import java.sql.*;
//import java.util.*;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//
//
//@WebServlet("/ViewReceivedServlet")
//public class ViewReceivedServlet extends HttpServlet {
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
//
//        List<Map<String, Object>> receivedFiles = new ArrayList<>();
//        System.out.println("Logged in userId = " + userId);
//
//        try (Connection con = com.nt.util.DBConnection.getConnection()) {
//
//            String sql =
//                "SELECT d.id, d.filename, u.username AS sender, s.created_at " +
//                "FROM shares s " +
//                "JOIN documents d ON s.document_id = d.id " +
//                "JOIN users u ON s.from_user_id = u.id " +
//                "WHERE s.to_user_id=?";
//
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setInt(1, userId);
//
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                Map<String, Object> row = new HashMap<>();
//                row.put("id", rs.getInt("id"));
//                row.put("filename", rs.getString("filename"));
//                row.put("sender", rs.getString("sender"));
//                row.put("date", rs.getTimestamp("created_at"));
//                receivedFiles.add(row);
//            }
//
//            req.setAttribute("receivedFiles", receivedFiles);
//            req.getRequestDispatcher("receivedFiles.jsp")
//               .forward(req, resp);
//
//        } catch (Exception e) {
//            throw new ServletException(e);
//        }
//    }
//}

package com.nt.main;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewReceivedServlet")
public class ViewReceivedServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        String username = (String) session.getAttribute("username");

        List<Map<String, Object>> receivedFiles = new ArrayList<>();

        try (Connection con = com.nt.util.DBConnection.getConnection()) {

            String sql =
                "SELECT d.id, d.filename, u.username AS sender, s.created_at " +
                "FROM shares s " +
                "JOIN documents d ON s.document_id = d.id " +
                "JOIN users u ON s.from_user_id = u.id " +
                "WHERE s.to_user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("filename", rs.getString("filename"));
                row.put("sender", rs.getString("sender"));
                row.put("date", rs.getTimestamp("created_at"));
                receivedFiles.add(row);
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>Received Files</title>");
        out.println("<style>");
        out.println("body {font-family:'Segoe UI';background:linear-gradient(135deg,#f093fb,#f5576c);margin:0;display:flex;flex-direction:column;min-height:100vh;}");
        out.println("header{background:#003366;color:white;text-align:center;padding:18px;font-size:22px;font-weight:bold;box-shadow:0 4px 8px rgba(0,0,0,0.2);}");
        out.println("main{flex:1;}");
        out.println("h2{text-align:center;color:#2c3e50;margin-top:30px;}");
        out.println(".top-links{text-align:center;margin-bottom:25px;}");
        out.println(".top-links a{background:#3498db;color:white;padding:8px 15px;border-radius:6px;margin:0 5px;text-decoration:none;font-weight:bold;}");
        out.println(".top-links a:hover{background:#1d6fa5;}");
        out.println("table{border-collapse:collapse;width:80%;margin:0 auto;background:#fff;box-shadow:0 0 10px rgba(0,0,0,0.1);border-radius:10px;overflow:hidden;}");
        out.println("th{background:#3498db;color:#fff;padding:12px 15px;text-align:left;}");
        out.println("td{padding:12px 15px;border-bottom:1px solid #ddd;}");
        out.println("tr:hover{background:#f1f9ff;}");
        out.println(".btn-download{background:#2ecc71;color:white;border:none;border-radius:6px;padding:6px 12px;font-weight:bold;cursor:pointer;}");
        out.println(".btn-download:hover{background:#27ae60;}");
        out.println("footer{text-align:center;padding:5px;background:#003366;color:white;margin-top:auto;}");
        out.println("</style></head><body>");

        out.println("<header>Privacy-Preserving Data Exchange in Federated Cloud Environments</header>");
        out.println("<main>");
        out.println("<h2>Welcome, " + username + "</h2>");

        out.println("<div class='top-links'>");
        out.println("<a href='viewFiles.jsp'>My Files</a>");
//        out.println("<a href='upload.jsp'>Upload</a>");
        out.println("<a href='index.jsp'>Home Page</a>");
        out.println("</div>");

        out.println("<h3 style='text-align:center;color:#2c3e50;'>Received Files</h3>");

        out.println("<table>");
        out.println("<tr><th>ID</th><th>File Name</th><th>Sender</th><th>Shared On</th><th>Action</th></tr>");

        if (receivedFiles.isEmpty()) {
            out.println("<tr><td colspan='5' style='text-align:center;'>No files received yet.</td></tr>");
        } else {
            for (Map<String, Object> file : receivedFiles) {
                out.println("<tr>");
                out.println("<td>" + file.get("id") + "</td>");
                out.println("<td>" + file.get("filename") + "</td>");
                out.println("<td>" + file.get("sender") + "</td>");
                out.println("<td>" + file.get("date") + "</td>");
                out.println("<td>");
                out.println("<a href='DownloadServlet?docId=" + file.get("id") + "&mode=decrypt'>");
                out.println("<button class='btn-download'>Download</button>");
                out.println("</a>");
                out.println("</td>");
                out.println("</tr>");
            }
        }
        


        out.println("</table>");
        out.println("</main>");
        out.println("<footer>© 2025 Secure Data Sharing Project</footer>");
        out.println("</body></html>");
    }
}