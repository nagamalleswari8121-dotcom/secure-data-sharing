package com.nt.main;

import com.nt.util.CryptoUtil;
import com.nt.dao.DocumentDAO;
import com.nt.dao.UserDAO;
import com.nt.dao.AuditDAO;
import com.nt.model.Document;
import com.nt.model.User;
import java.nio.file.Path;
import javax.servlet.http.Part;



import javax.crypto.SecretKey;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Paths;
import java.util.Base64;

@WebServlet("/UploadServlet")
@MultipartConfig
public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws ServletException {

        try {
           
            HttpSession s = req.getSession(false);
            if (s == null || s.getAttribute("userId") == null) {
                resp.sendRedirect("jsp/login.jsp?err=login");
                return;
            }

            int userId = (int) s.getAttribute("userId");
            String title = req.getParameter("title");
            Part filePart = req.getPart("file");

            if (filePart == null || filePart.getSize() == 0) {
                resp.sendRedirect("viewFiles.jsp?err=nofile");
                return;
            }
            
            String originalFileName;
            originalFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            
            byte[] fileBytes;
            try (InputStream is = filePart.getInputStream();
                 ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
                byte[] buf = new byte[4096];
                int r;
                while ((r = is.read(buf)) != -1) bos.write(buf, 0, r);
                fileBytes = bos.toByteArray();
            }

            SecretKey aes = CryptoUtil.generateAESKey();
            byte[] iv = CryptoUtil.randomIv();
            byte[] enc = CryptoUtil.encryptAES(fileBytes, aes, iv);
            User owner = UserDAO.findById(userId);

            if (owner == null) {
                throw new ServletException("User not found in database.");
            }

            String publicKeyStr = owner.getPublicKey();
            if (publicKeyStr == null || publicKeyStr.trim().isEmpty()) {
                throw new ServletException("Public key missing for user: " + owner.getUsername()
                        + ". Please re-register or contact admin.");
            }

            
            String wrapped = CryptoUtil.wrapKey(aes, CryptoUtil.stringToPublicKey(publicKeyStr));

           
            Document d = new Document();
            d.setOwnerId(userId);
            d.setTitle(title);
            d.setEncryptedData(enc);
            d.setIv(iv);
            d.setAesKeyWrapped(wrapped);
            d.setFilename(originalFileName);

           
            int docId = DocumentDAO.saveDocument(d);
            AuditDAO.addEntry(userId, "UPLOAD", docId);

            
            resp.sendRedirect("viewFiles.jsp?msg=uploaded");

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("File upload failed: " + e.getMessage(), e);
        }
    }
}
