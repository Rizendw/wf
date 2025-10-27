package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.model.JobApplication;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.User;
import com.mountblue.wellfoundclone.repository.JobDetailRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class JobDetailsService {
    private final JobDetailRepository jobDetailRepository;
    private final UserService userService;

    public JobDetailsService(JobDetailRepository jobDetailRepository, UserService userService) {
        this.jobDetailRepository = jobDetailRepository;
        this.userService = userService;
    }

    public JobDetails getJobDetailsById(Long id) {
        return jobDetailRepository.findById(id).orElse(null);
    }


    public List<JobDetails> findFilteredJobs(Specification<JobDetails> spec, Sort sort) {
        return jobDetailRepository.findAll(spec, sort);
    }

    public boolean hasUserApplied(Long jobId, Long userId) {
        JobDetails jobDetails = jobDetailRepository.findById(jobId).orElse(null);
        User user = userService.getUserById(userId);

        Set<JobApplication> jobApplications = jobDetails.getApplications();

        for (JobApplication jobApplication : jobApplications) {
            if (user.getId()==jobApplication.getCandidate().getUser().getId()) {
                return true;
            }else{
                continue;
            }
        }
        return false;
    }

}
