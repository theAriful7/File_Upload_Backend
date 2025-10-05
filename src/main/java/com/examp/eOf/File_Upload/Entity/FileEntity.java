package com.examp.eOf.File_Upload.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String originalName;

    private String fileType;

    private String filePath;

    private Long fileSize;

    private LocalDateTime uploadTime;

    // ✅ Custom Constructor (for service use)
    public FileEntity(String fileName, String originalName, String fileType, String filePath, Long fileSize) {
        this.fileName = fileName;
        this.originalName = originalName;
        this.fileType = fileType;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.uploadTime = LocalDateTime.now();
    }
}
