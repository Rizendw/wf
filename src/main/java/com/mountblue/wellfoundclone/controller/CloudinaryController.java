package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.service.CloudinaryImageStorage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Controller
@RequestMapping("/api/images")
public class CloudinaryController {
    private final CloudinaryImageStorage cloudinaryImageStorage;

    public CloudinaryController(CloudinaryImageStorage cloudinaryImageStorage) {
        this.cloudinaryImageStorage = cloudinaryImageStorage;
    }

    @PostMapping("/upload")
    @ResponseBody
    public ResponseEntity<Map<String, String>> uploadImage(
            @RequestParam("image") MultipartFile image) {
          String companyName = "abcd";
        try {
            String imageUrl = String.valueOf(cloudinaryImageStorage.uploadLogo(image, companyName));
            return ResponseEntity.ok(Map.of("url", imageUrl));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to upload image"));
        }
    }
}
