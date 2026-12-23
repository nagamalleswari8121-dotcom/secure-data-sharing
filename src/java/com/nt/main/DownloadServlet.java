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
import java.io.OutputStream;
import java.security.PrivateKey;

@WebServlet("/DownloadServlet")
public class DownloadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {

        try {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("userId") == null) {
                resp.sendRedirect("login.jsp?err=login");
                return;
            }

            int userId = (int) session.getAttribute("userId");
            int docId = Integer.parseInt(req.getParameter("docId"));
            String mode = req.getParameter("mode"); 

            Document doc = DocumentDAO.findById(docId);
            if (doc == null) {
                resp.sendRedirect("viewFiles.jsp?err=nodoc");
                return;
            }

            String fileName = doc.getFilename(); 

       
            if ("encrypted".equalsIgnoreCase(mode)) {
                resp.setContentType("application/octet-stream");
                resp.setHeader("Content-Disposition",
                        "attachment; filename=\"" + fileName + ".encrypted\"");
                try (OutputStream os = resp.getOutputStream()) {
                    os.write(doc.getEncryptedData());
                    os.flush();
                }
                AuditDAO.addEntry(userId, "DOWNLOAD_ENCRYPTED", docId);
                return;
            }

            
            String wrappedForUser = (doc.getOwnerId() == userId)
                    ? doc.getAesKeyWrapped()
                    : DocumentDAO.getRewrappedKeyForUser(docId, userId);

            if (wrappedForUser == null || wrappedForUser.isEmpty()) {
                resp.sendRedirect("viewFiles.jsp?err=noaccess");
                return;
            }

            User user = UserDAO.findById(userId);
            if (user == null) {
                resp.sendRedirect("login.jsp?err=user");
                return;
            }

            String encryptedPrivKey = user.getPrivateKeyEncrypted();
            String password = (String) session.getAttribute("password");

            if (encryptedPrivKey == null || password == null) {
                resp.sendRedirect("login.jsp?err=login");
                return;
            }

            
            PrivateKey priv = CryptoUtil.decryptPrivateKeyWithPassword(encryptedPrivKey, password);
            if (priv == null) {
                resp.sendRedirect("viewFiles.jsp?err=badkey");
                return;
            }

      
            SecretKey aes = CryptoUtil.unwrapKey(wrappedForUser, priv);
            if (aes == null) {
                resp.sendRedirect("viewFiles.jsp?err=badkey");
                return;
            }

            byte[] plain = CryptoUtil.decryptAES(doc.getEncryptedData(), aes, doc.getIv());

          
            String mimeType = getServletContext().getMimeType(fileName);
            if (mimeType == null) mimeType = "application/octet-stream";

          
            resp.setContentType(mimeType);
            resp.setHeader("Content-Disposition",
                    "attachment; filename=\"" + fileName + "\"");

            
            try (OutputStream os = resp.getOutputStream()) {
                os.write(plain);
                os.flush();
            }

            AuditDAO.addEntry(userId, "DOWNLOAD_DECRYPTED", docId);

        } catch (Exception e) {
            e.printStackTrace();
            String msg = e.getClass().getSimpleName() + ":" + e.getMessage();
            resp.sendRedirect("viewFiles.jsp?err=badkey&msg=" + msg);
        }
    }
}
