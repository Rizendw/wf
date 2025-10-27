package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByJobSeekerProfileId(Long profileId);
}
