package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Long> {
    List<Education> findByJobSeekerProfileId(Long profileId);
}
