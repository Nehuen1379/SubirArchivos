package com.example.catboxpoc.controller;

import com.example.catboxpoc.model.FileMeta;
import com.example.catboxpoc.repository.FileMetaRepository;
import com.example.catboxpoc.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private FileMetaRepository fileMetaRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            FileMeta savedMeta = fileStorageService.store(file);

            // URL para compartir el archivo (coincide con el endpoint de descarga)
            String fileUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/api/files/download/")
                    .path(savedMeta.getId().toString())
                    .toUriString();

            return ResponseEntity.ok(fileUrl);

        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body("Error al guardar el archivo: " + e.getMessage());
        }
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {
        Optional<FileMeta> fileMetaOpt = fileMetaRepository.findById(id);

        if (fileMetaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        FileMeta meta = fileMetaOpt.get();
        Path path = Paths.get(UPLOAD_DIR + meta.getStoredName());

        try {
            byte[] data = Files.readAllBytes(path);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + meta.getOriginalName() + "\"")
                    .contentType(MediaType.parseMediaType(meta.getMimeType()))
                    .body(data);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
