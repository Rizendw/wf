package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    public List<JobApplication> findAll();

    public JobApplication findById(long id);

    public List<JobApplication> findByJobDetailsId(Long jobId);
}
