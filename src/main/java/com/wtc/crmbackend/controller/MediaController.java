package com.wtc.crmbackend.controller;

import com.wtc.crmbackend.model.MediaFile;
import com.wtc.crmbackend.repository.MediaFileRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping("/media")
@CrossOrigin("*")
public class MediaController {

    private final MediaFileRepository repository;

    public MediaController(MediaFileRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/upload")
    public MediaFile upload(
            @RequestParam("file") MultipartFile file,
            HttpServletRequest request
    ) throws Exception {

        String uploadsDir = "uploads";
        Files.createDirectories(Path.of(uploadsDir));

        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            originalName = "arquivo";
        }

        originalName = originalName.replaceAll("[^a-zA-Z0-9\\.\\-_]", "_");

        String fileName = System.currentTimeMillis() + "-" + originalName;

        Path path = Path.of(uploadsDir, fileName);

        Files.write(path, file.getBytes());

        MediaFile media = new MediaFile();
        media.setOriginalName(originalName);
        media.setFileName(fileName);
        media.setMimeType(file.getContentType());
        media.setSize(file.getSize());
        media.setUrl("http://localhost:8080/uploads/" + fileName);

        return repository.save(media);
    }
}