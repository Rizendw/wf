package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Preferences;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PreferenceRepository extends JpaRepository<Preferences, Long> {
    Optional<Preferences> findByJobSeekerProfileId(Long profileId);

}
