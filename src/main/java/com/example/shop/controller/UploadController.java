package com.example.shop.controller;

import com.example.shop.dto.UploadResponse;
import com.example.shop.service.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/uploads")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UploadController {
    private final UploadService uploadService;

    @PostMapping("/products")
    @PreAuthorize("hasRole('ADMIN')")
    public UploadResponse uploadProductImage(@RequestParam("file") MultipartFile file) {
        return uploadService.uploadProductImage(file);
    }
}
