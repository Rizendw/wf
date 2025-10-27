package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.JobApplication;
import com.mountblue.wellfoundclone.model.JobDetails;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationRequestDto {
    private Long candidateId;
    private Long jobPostId;
    private String applicationStatus;

    public static JobApplicationRequestDto from(JobApplication jobApplication){
        JobApplicationRequestDto jobApplicationRequestDto = new JobApplicationRequestDto();
        jobApplicationRequestDto.setCandidateId(jobApplication.getCandidate().getId());
        jobApplicationRequestDto.setJobPostId(jobApplication.getJobDetails().getId());
        jobApplicationRequestDto.setApplicationStatus(jobApplication.getApplicationStatus());

        return jobApplicationRequestDto;
    }
}
