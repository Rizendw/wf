package com.mountblue.wellfoundclone.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.mountblue.wellfoundclone.service.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryServiceImpl implements CloudinaryService {

    private final Cloudinary cloudinary;

    @SuppressWarnings("unchecked")
    @Override
    public Map<String, Object> uploadImage(MultipartFile file) throws IOException {
        return(Map<String, Object>) cloudinary.uploader().
                upload(file.getBytes(),
                        ObjectUtils.asMap("folder", "profile_photos"));
    }

    @Override
    public void delete(String publicId) throws IOException {
        cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("folder", "profile_photos"));
    }
}
