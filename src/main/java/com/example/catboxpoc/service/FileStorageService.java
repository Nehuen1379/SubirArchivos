package com.example.catboxpoc.service;


import com.example.catboxpoc.model.FileMeta;
import com.example.catboxpoc.repository.FileMetaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class FileStorageService {


    private final Path uploadDir;
    private final FileMetaRepository repo;


    public FileStorageService(@Value("${file.upload-dir}") String uploadDir, FileMetaRepository repo) throws IOException {
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.repo = repo;
        Files.createDirectories(this.uploadDir);
    }


    public FileMeta store(MultipartFile file) throws IOException {
        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
        String ext = "";
        int dotIndex = originalFilename.lastIndexOf('.');
        if (dotIndex > 0) ext = originalFilename.substring(dotIndex);


        String storedName = UUID.randomUUID().toString().substring(0,8) + ext;
        Path target = this.uploadDir.resolve(storedName);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);


        FileMeta meta = new FileMeta(storedName, originalFilename, file.getContentType(), file.getSize(), LocalDateTime.now());
        return repo.save(meta);
    }


    public Path load(String storedName) {
        return this.uploadDir.resolve(storedName).normalize();
    }
}