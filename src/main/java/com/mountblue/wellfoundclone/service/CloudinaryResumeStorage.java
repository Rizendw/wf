package com.mountblue.wellfoundclone.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CloudinaryResumeStorage {
    private final Cloudinary cloudinary;

    private static final long MAX_BYTES = 10L * 1024 * 1024;

    private static final Set<String> ALLOWED = Set.of(
            "application/pdf",
            "application/msword",
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
    );

    public UploadResult uploadResume( MultipartFile file) {
        if (file == null || file.isEmpty()) throw new IllegalArgumentException("Resume is required");
        if (file.getSize() > MAX_BYTES) throw new IllegalArgumentException("Resume too large (max 10 MB)");

        String contentType = safe(file.getContentType());
        if (!ALLOWED.contains(contentType)) {
            throw new IllegalArgumentException("Unsupported resume type: " + contentType);
        }

        String publicId = "wellfound/resumes/" +  "/" + UUID.randomUUID();


        try {
            Map<?, ?> resp = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap(
                    "public_id", publicId,
                    "folder", "wellfound/resumes/",
                    "resource_type", "raw",          // important for PDFs/DOCX
                    "type", "authenticated",         // private; signed-URL required
                    "overwrite", true,
                    "invalidate", true,
                    "use_filename", false,
                    "unique_filename", false,
                    "tags", Arrays.asList("candidate", "resume")
            ));
            String secureUrl = (String) resp.get("secure_url");
            return new UploadResult(publicId, secureUrl, file.getOriginalFilename(), contentType, file.getSize());
        } catch (Exception e) {
            throw new RuntimeException("Cloudinary resume upload failed", e);
        }
    }
    private String safe(String s) {
        return s == null ? "" : s;
    }

    public record UploadResult(String publicId, String secureUrl, String originalFilename,
                               String contentType, long sizeBytes) {

    }

    public void delete(String publicId) {
        if (publicId == null || publicId.isBlank()) return;
        try {
            cloudinary.uploader().destroy(publicId, ObjectUtils.asMap(
                    "resource_type", "raw",
                    "type", "authenticated",
                    "invalidate", true
            ));
        } catch (Exception ignored) {}
    }
}
