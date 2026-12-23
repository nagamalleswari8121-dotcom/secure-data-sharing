package com.nt.main;

import com.nt.dao.AuditDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/AuditServlet")
public class AuditServlet extends HttpServlet {
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<String[]> rows = AuditDAO.allEntries();
            req.setAttribute("rows", rows);
            req.getRequestDispatcher("/auditLog.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
