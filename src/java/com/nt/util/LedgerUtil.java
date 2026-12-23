package com.nt.util;

import java.security.MessageDigest;
import java.util.Base64;

public class LedgerUtil {
    public static String computeHash(String prev, String actor, String action, String target, String time) {
        try {
            String data = (prev == null ? "0" : prev) + "|" + actor + "|" + action + "|" + target + "|" + time;
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(data.getBytes("UTF-8"));
            return Base64.getEncoder().encodeToString(h);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
