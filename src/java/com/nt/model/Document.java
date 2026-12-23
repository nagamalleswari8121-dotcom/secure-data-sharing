package com.nt.model;

import java.sql.Timestamp;

public class Document {
    private int id;
    private int ownerId;
    private String title;
    private byte[] encryptedData;
    private byte[] iv;
    private String aesKeyWrapped;
    private Timestamp createdAt;
    private String filename;
    // getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public byte[] getEncryptedData() { return encryptedData; }
    public void setEncryptedData(byte[] encryptedData) { this.encryptedData = encryptedData; }
    public byte[] getIv() { return iv; }
    public void setIv(byte[] iv) { this.iv = iv; }
    public String getAesKeyWrapped() { return aesKeyWrapped; }
    public void setAesKeyWrapped(String aesKeyWrapped) { this.aesKeyWrapped = aesKeyWrapped; }
    public java.sql.Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.sql.Timestamp createdAt) { this.createdAt = createdAt; }
    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }
}
