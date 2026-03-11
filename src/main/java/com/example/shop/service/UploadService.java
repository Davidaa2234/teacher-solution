package com.example.shop.service;

import com.example.shop.dto.UploadResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class UploadService {
    @Value("${app.upload-dir:uploads}")
    private String uploadDir;

    public UploadResponse uploadProductImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("請選擇要上傳的圖片");
        }

        String originalName = file.getOriginalFilename() == null ? "image" : file.getOriginalFilename();
        String extension = originalName.contains(".") ? originalName.substring(originalName.lastIndexOf('.')) : "";
        String savedName = UUID.randomUUID() + extension;
        Path targetDir = Paths.get(uploadDir, "products").toAbsolutePath().normalize();
        Path targetFile = targetDir.resolve(savedName);

        try {
            Files.createDirectories(targetDir);
            Files.copy(file.getInputStream(), targetFile, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("圖片上傳失敗", e);
        }

        return UploadResponse.builder().fileName(savedName).imageUrl("/uploads/products/" + savedName).build();
    }
}
