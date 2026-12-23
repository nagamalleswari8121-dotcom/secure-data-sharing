package com.nt.main;

import com.nt.util.CryptoUtil;
import com.nt.util.DBConnection;
import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Base64;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String uname = req.getParameter("username");
        String pass = req.getParameter("password");
        String email = req.getParameter("email");

        try (Connection con = DBConnection.getConnection()) {

           
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
            kpg.initialize(2048);
            KeyPair kp = kpg.generateKeyPair();
            String publicKeyStr = Base64.getEncoder().encodeToString(kp.getPublic().getEncoded());
            String privateKeyStr = Base64.getEncoder().encodeToString(kp.getPrivate().getEncoded());
             String encryptedPrivateKey = CryptoUtil.encryptPrivateKeyWithPassword(privateKeyStr, pass);

            String sql = "INSERT INTO users (username, email, password, public_key, private_key_encrypted, approved) VALUES (?, ?, ?, ?, ?, false)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, uname);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.setString(4, publicKeyStr);
                ps.setString(5, encryptedPrivateKey);
                ps.executeUpdate();
            }

          
            req.setAttribute("registered", true);
            RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
            rd.forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
           
            req.setAttribute("error", "Registration failed. Please try again.");
            RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
            rd.forward(req, resp);
        }
    }
}
