package com.nt.main;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
    private static final String ADMIN_USER = "cloud";
    private static final String ADMIN_PASS = "cloud@123";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("admin", true);
            resp.sendRedirect("adminDashboard.jsp");
        } else {
            resp.sendRedirect("jsp/adminLogin.jsp?err=Invalid+Credentials");
        }
    }
}
