package com.examp.eOf.File_Upload.Service;

import com.examp.eOf.File_Upload.DTO.FileDTO;
import com.examp.eOf.File_Upload.Entity.FileEntity;
import com.examp.eOf.File_Upload.Repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FileService {

    private final FileRepository fileRepository;

    public FileService(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    private final String UPLOAD_DIR = "uploads/";

    public FileDTO uploadFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be empty");
        }

        // Allow only some types
        String contentType = file.getContentType();
        if (contentType == null || !(contentType.startsWith("image/") || contentType.equals("application/pdf"))) {
            throw new IllegalArgumentException("Only image or PDF files are allowed!");
        }

        // Create folder if not exists
        File directory = new File(UPLOAD_DIR);
        if (!directory.exists()) directory.mkdirs();

        // Generate unique file name
        String uniqueName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        String filePath = UPLOAD_DIR + uniqueName;

        // Save file physically
        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

        // Save to DB
        FileEntity fileEntity = new FileEntity(uniqueName, file.getOriginalFilename(), file.getContentType(), filePath, file.getSize());
        FileEntity saved = fileRepository.save(fileEntity);

        // Return DTO
        return new FileDTO(saved.getId(), saved.getOriginalName(), saved.getFileType(), saved.getFileSize(), saved.getUploadTime());
    }

    public List<FileDTO> getAllFiles() {
        return fileRepository.findAll().stream()
                .map(fileEntity -> new FileDTO(
                        fileEntity.getId(),
                        fileEntity.getOriginalName(),
                        fileEntity.getFileType(),
                        fileEntity.getFileSize(),
                        fileEntity.getUploadTime()
                ))
                .collect(Collectors.toList());
    }
}
