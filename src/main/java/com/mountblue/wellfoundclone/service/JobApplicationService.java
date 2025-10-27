package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.dto.JobApplicationRequestDto;
import com.mountblue.wellfoundclone.model.ApplicationStatus;
import com.mountblue.wellfoundclone.model.JobApplication;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import com.mountblue.wellfoundclone.repository.JobApplicationRepository;
import com.mountblue.wellfoundclone.service.impl.JobSeekerProfileServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;
    private final RecruitService recruitService;
    private final JobSeekerProfileServiceImpl jobSeekerProfileService;

    public JobApplicationService(JobApplicationRepository jobApplicationRepository, RecruitService recruitService, JobSeekerProfileServiceImpl jobSeekerProfileService) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.recruitService = recruitService;
        this.jobSeekerProfileService = jobSeekerProfileService;
    }



    public JobApplication applyForJob(JobApplicationRequestDto  jobApplicationRequestDto) {
        JobSeekerProfile candidate = jobSeekerProfileService.findJobSeekerProfileById(jobApplicationRequestDto.getCandidateId());
        JobDetails job = recruitService.findByJobId(jobApplicationRequestDto.getJobPostId());

        JobApplication newJobApplication = new JobApplication();
        newJobApplication.setCandidate(candidate);
        newJobApplication.setJobDetails(job);
        newJobApplication.setApplicationStatus(jobApplicationRequestDto.getApplicationStatus());

        return jobApplicationRepository.save(newJobApplication);
    }

    public List<JobApplication> findByJobId(Long jobId) {
        return jobApplicationRepository.findByJobDetailsId(jobId);
    }

    public void updateStatus(Long applicationId, ApplicationStatus newStatus) {
        JobApplication app = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));
        app.setStatus(newStatus);
        jobApplicationRepository.save(app);
    }
    public Long getJobId(Long applicationId) {
        return jobApplicationRepository.findById(applicationId)
                .map(a -> a.getJobDetails().getId())
                .orElse(null);
    }



    public List<JobApplication> showAllJobApplications() {
        return jobApplicationRepository.findAll();
    }

    public JobApplication findJobApplicationById(long id) {
        return jobApplicationRepository.findById(id);
    }
}
