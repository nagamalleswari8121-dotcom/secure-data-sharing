package com.nt.main;

import com.nt.dao.UserDAO;
import com.nt.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            User u = UserDAO.findByUsername(username);
            if (u == null) {
                resp.sendRedirect("login.jsp?err=invalid");
                return;
            }

        
            if (!password.equals(u.getPasswordHash())) {
                resp.sendRedirect("login.jsp?err=invalid");
                return;
            }

           
            if (!UserDAO.isApproved(u.getId())) {
                resp.sendRedirect("login.jsp?err=notapproved");
                return;
            }

          
            String privateKeyEnc = u.getPrivateKeyEncrypted();
            if (privateKeyEnc != null && !privateKeyEnc.contains(":")) {
                String newEncryptedKey =
                        com.nt.util.CryptoUtil.encryptPrivateKeyWithPassword(privateKeyEnc, password);
                UserDAO.updatePrivateKey(u.getId(), newEncryptedKey);
                u.setPrivateKeyEncrypted(newEncryptedKey);
            }
        System.out.println("Logged userId: " + u.getId());

            HttpSession s = req.getSession();
            s.setAttribute("userId", u.getId());
            s.setAttribute("username", u.getUsername());
            s.setAttribute("password", password);
            resp.sendRedirect("viewFiles.jsp");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
