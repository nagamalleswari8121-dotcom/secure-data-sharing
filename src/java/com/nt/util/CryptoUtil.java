package com.nt.util;

import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;
import java.security.spec.*;
import java.util.Base64;

public class CryptoUtil {
    public static KeyPair generateRSAKeyPair() throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        return kpg.generateKeyPair();
    }

    public static String publicKeyToString(PublicKey pub) {
        return Base64.getEncoder().encodeToString(pub.getEncoded());
    }

    public static String privateKeyToString(PrivateKey priv) {
        return Base64.getEncoder().encodeToString(priv.getEncoded());
    }

    public static PublicKey stringToPublicKey(String data) throws Exception {
        if (data == null || data.isEmpty()) throw new IllegalArgumentException("Public key string is empty");
        byte[] bytes = Base64.getDecoder().decode(data);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(bytes);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePublic(spec);
    }

    public static PrivateKey stringToPrivateKey(String data) throws Exception {
        if (data == null || data.isEmpty()) throw new IllegalArgumentException("Private key string is empty");
        byte[] bytes = Base64.getDecoder().decode(data);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(bytes);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePrivate(spec);
    }

    public static SecretKey generateAESKey() throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("AES");
        kg.init(128);
        return kg.generateKey();
    }

    public static byte[] encryptAES(byte[] plain, SecretKey key, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        return cipher.doFinal(plain);
    }

    public static byte[] decryptAES(byte[] cipherText, SecretKey key, byte[] iv) throws Exception {
        if (cipherText == null || key == null || iv == null)
            throw new IllegalArgumentException("Invalid AES decryption input");
        if (iv.length != 16)
            throw new IllegalArgumentException("AES IV must be 16 bytes");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        return cipher.doFinal(cipherText);
    }

   
    public static String wrapKey(SecretKey aesKey, PublicKey rsaPub) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(Cipher.WRAP_MODE, rsaPub);
        byte[] wrapped = cipher.wrap(aesKey);
        return Base64.getEncoder().encodeToString(wrapped);
    }

    public static SecretKey unwrapKey(String wrappedBase64, PrivateKey rsaPriv) throws Exception {
        if (wrappedBase64 == null || wrappedBase64.isEmpty())
            throw new IllegalArgumentException("Wrapped AES key is empty");

        byte[] wrapped = Base64.getDecoder().decode(wrappedBase64);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(Cipher.UNWRAP_MODE, rsaPriv);
        return (SecretKey) cipher.unwrap(wrapped, "AES", Cipher.SECRET_KEY);
    }

    
    public static String encryptPrivateKeyWithPassword(String privateKeyBase64, String password) throws Exception {
        if (privateKeyBase64 == null || password == null)
            throw new IllegalArgumentException("Null input to encrypt private key");

        byte[] salt = randomSalt();
        SecretKeySpec key = deriveKey(password, salt);
        byte[] iv = randomIv();
        byte[] encrypted = encryptAES(Base64.getDecoder().decode(privateKeyBase64), key, iv);

        return Base64.getEncoder().encodeToString(salt) + ":" +
               Base64.getEncoder().encodeToString(iv) + ":" +
               Base64.getEncoder().encodeToString(encrypted);
    }

    public static PrivateKey decryptPrivateKeyWithPassword(String encrypted, String password) throws Exception {
        if (encrypted == null || encrypted.isEmpty())
            throw new IllegalArgumentException("Encrypted private key is empty");

        String[] parts = encrypted.split(":");
        byte[] salt, iv, ciphertext;

        if (parts.length == 3) { // New format: salt:iv:ciphertext
            salt = Base64.getDecoder().decode(parts[0]);
            iv = Base64.getDecoder().decode(parts[1]);
            ciphertext = Base64.getDecoder().decode(parts[2]);
        } else if (parts.length == 2) { // Old format: iv:ciphertext
            salt = "staticSalt12345".getBytes(); // demo only
            iv = Base64.getDecoder().decode(parts[0]);
            ciphertext = Base64.getDecoder().decode(parts[1]);
        } else {
            throw new IllegalArgumentException("Invalid private key format");
        }

        if (iv.length != 16)
            throw new IllegalArgumentException("Private key IV must be 16 bytes");

        SecretKeySpec key = deriveKey(password, salt);
        byte[] pkBytes = decryptAES(ciphertext, key, iv);

        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(pkBytes);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePrivate(spec);
    }

    private static SecretKeySpec deriveKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 128);
        SecretKey tmp = factory.generateSecret(spec);
        return new SecretKeySpec(tmp.getEncoded(), "AES");
    }

 
    public static byte[] randomIv() {
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        return iv;
    }
    
    public static byte[] randomSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return salt;
    }
    
   
}
