package com.nt.main;

import com.nt.dao.DocumentDAO;
import com.nt.dao.UserDAO;
import com.nt.dao.AuditDAO;
import com.nt.model.Document;
import com.nt.model.User;
import com.nt.util.CryptoUtil;

import javax.crypto.SecretKey;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ShareServlet")
public class ShareServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession s = req.getSession(false);
            if (s==null || s.getAttribute("userId")==null) {
                resp.sendRedirect("login.jsp?err=login");
                return;
            }
            int fromUser = (int) s.getAttribute("userId");
            int docId = Integer.parseInt(req.getParameter("docId"));
            String toUsername = req.getParameter("toUser");

            User toUser = UserDAO.findByUsername(toUsername);
            if (toUser == null) {
                resp.sendRedirect("viewFiles.jsp?err=user");
                return;
            }

            Document d = DocumentDAO.findById(docId);
            if (d == null || d.getOwnerId() != fromUser) {
                resp.sendRedirect("viewFiles.jsp?err=access");
                return;
            }

            String ownerPrivEnc = UserDAO.findById(fromUser).getPrivateKeyEncrypted();
            String password = (String) s.getAttribute("password"); 
            java.security.PrivateKey ownerPriv = CryptoUtil.decryptPrivateKeyWithPassword(ownerPrivEnc, password);
            SecretKey aes = CryptoUtil.unwrapKey(d.getAesKeyWrapped(), ownerPriv);

      
            java.security.PublicKey toPub = CryptoUtil.stringToPublicKey(toUser.getPublicKey());
            String rewrapped = CryptoUtil.wrapKey(aes, toPub);

            
            DocumentDAO.saveShare(docId, fromUser, toUser.getId(), rewrapped);

            AuditDAO.addEntry(fromUser, "SHARE", docId);

            resp.sendRedirect("viewFiles.jsp?msg=shared");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
