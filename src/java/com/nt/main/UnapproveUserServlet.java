package com.nt.main;

import com.nt.dao.UserDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/UnapproveUserServlet")
public class UnapproveUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            UserDAO.setApproved(id, false);
            resp.sendRedirect("adminDashboard.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
