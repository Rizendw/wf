package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.JobDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface JobDetailRepository extends JpaRepository<JobDetails, Long>, JpaSpecificationExecutor<JobDetails> {

    public JobDetails findById(long id);  //already present in JpaRepository as Optional and Long
}
