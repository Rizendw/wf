package com.mountblue.wellfoundclone.controller;


import com.mountblue.wellfoundclone.service.CloudinaryResumeStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Controller
@RequestMapping("/api/resume")
public class ResumeUploadController {
    private final CloudinaryResumeStorage cloudinaryResumeStorage;

    @Autowired
    public ResumeUploadController(CloudinaryResumeStorage cloudinaryResumeStorage) {
        this.cloudinaryResumeStorage = cloudinaryResumeStorage;
    }

    @PostMapping("/upload")
    @ResponseBody
    public ResponseEntity<Map<String, String>> uploadImage(
            @RequestParam("resume") MultipartFile resume) {
        String companyName = "abcd";
        try {
            String resumeUrl = String.valueOf(cloudinaryResumeStorage.uploadResume(resume));
            return ResponseEntity.ok(Map.of("url", resumeUrl));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to upload image"));
        }
    }

}
