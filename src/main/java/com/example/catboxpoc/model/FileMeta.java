package com.example.catboxpoc.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "file_meta")
public class FileMeta {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String storedName;


    private String originalName;
    private String mimeType;
    private Long size;
    private LocalDateTime uploadedAt;


    public FileMeta() {}


    public FileMeta(String storedName, String originalName, String mimeType, Long size, LocalDateTime uploadedAt) {
        this.storedName = storedName;
        this.originalName = originalName;
        this.mimeType = mimeType;
        this.size = size;
        this.uploadedAt = uploadedAt;
    }


    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getStoredName() { return storedName; }
    public void setStoredName(String storedName) { this.storedName = storedName; }


    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }


    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }


    public Long getSize() { return size; }
    public void setSize(Long size) { this.size = size; }


    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}