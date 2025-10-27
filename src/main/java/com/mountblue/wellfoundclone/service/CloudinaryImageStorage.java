package com.mountblue.wellfoundclone.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class CloudinaryImageStorage {
    private final Cloudinary cloudinary;

    public CloudinaryImageStorage(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public CloudinaryUploadResult uploadLogo(MultipartFile file, String companyName) {
        if (file == null || file.isEmpty())
            throw new IllegalArgumentException("Logo file is required");

        String ct = Optional.ofNullable(file.getContentType()).orElse("");
        if (!Set.of("image/png","image/jpeg","image/webp","image/svg+xml").contains(ct)) {
            throw new IllegalArgumentException("Unsupported image type");
        }

        try {
            String publicId = "welfound/logos/" + companyName + "-" + UUID.randomUUID();
            Map<String, Object> params = ObjectUtils.asMap(
                    "public_id", publicId,
                    "folder", "welfound/logos",
                    "overwrite", true,
                    "resource_type", "image",
                    "unique_filename", false,
                    "use_filename", false,
                    "invalidate", true,
                    "tags", Arrays.asList("company", "logo")
            );

            Map upload = cloudinary.uploader().upload(file.getBytes(), params);

            String secureUrl = (String) upload.get("secure_url");
            String finalPublicId = (String) upload.get("public_id");

            return new CloudinaryUploadResult(finalPublicId, secureUrl);

        }catch (IOException e) {
            throw new RuntimeException("Cloudinary upload failed", e);
        }
    }

    public record CloudinaryUploadResult(String publicId, String secureUrl){}
}
