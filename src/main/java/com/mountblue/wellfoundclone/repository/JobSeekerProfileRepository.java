package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface JobSeekerProfileRepository extends JpaRepository<JobSeekerProfile, Long> {
    Optional<JobSeekerProfile> findByEmailIgnoreCase(String email);

     public JobSeekerProfile findById(long id);

}

