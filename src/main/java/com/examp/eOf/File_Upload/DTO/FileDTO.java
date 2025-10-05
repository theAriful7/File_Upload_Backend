package com.examp.eOf.File_Upload.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileDTO {
    private Long id;
    private String originalName;
    private String fileType;
    private Long fileSize;
    private LocalDateTime uploadTime;
}
