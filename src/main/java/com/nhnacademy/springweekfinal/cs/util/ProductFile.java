package com.nhnacademy.springweekfinal.cs.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;

public class ProductFile {

    public static ImageData toBase64ImageData(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        String mimeType = file.getContentType();
        String base64Data = Base64.getEncoder().encodeToString(file.getBytes());

        return new ImageData(base64Data, mimeType);
    }
}