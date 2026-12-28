package com.shopcart.serviceIMPL;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;

@Service
public class StorageService {

    @Value("${app.upload-dir}")
    private String uploadDir;

    public String store(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return "placeholder.jpg";
        Path dir = Paths.get(uploadDir);
        if (!Files.exists(dir)) Files.createDirectories(dir);
        String fileName = Paths.get(file.getOriginalFilename()).getFileName().toString();
        file.transferTo(dir.resolve(fileName).toAbsolutePath());
        return fileName;
    }
}