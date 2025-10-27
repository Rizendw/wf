package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.ProfilePhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfilePhotoRepository extends JpaRepository<ProfilePhoto, Long> {
    Optional<ProfilePhoto> findByProfile_EmailIgnoreCase(String email);

}
