package com.examp.eOf.File_Upload.Controller;

import com.examp.eOf.File_Upload.DTO.FileDTO;
import com.examp.eOf.File_Upload.Service.FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")

public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            FileDTO uploadedFile = fileService.uploadFile(file);
            return ResponseEntity.ok(uploadedFile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET all files
    @GetMapping("/files")
    public ResponseEntity<?> getAllFiles() {
        return ResponseEntity.ok(fileService.getAllFiles());
    }
}
