package com.mountblue.wellfoundclone.restcontroller;

import com.mountblue.wellfoundclone.dto.JobSeekerProfileRequestDto;
import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import com.mountblue.wellfoundclone.service.JobSeekerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class JobSeekerProfileRestController {
    private final JobSeekerProfileService jobSeekerProfileService;

    @Autowired
    public JobSeekerProfileRestController(JobSeekerProfileService jobSeekerProfileService) {
        this.jobSeekerProfileService = jobSeekerProfileService;
    }

    @PostMapping("/save")
    public ResponseEntity<JobSeekerProfile> createProfile(
            @RequestBody JobSeekerProfileRequestDto jobSeekerProfileRequestDto) {
        System.out.println("called");
        JobSeekerProfile jobSeekerProfile = jobSeekerProfileService
                .saveOrUpdate(JobSeekerProfileRequestDto.toJobSeekerProfile(jobSeekerProfileRequestDto));

        if (jobSeekerProfile != null) {
            return ResponseEntity.ok(jobSeekerProfile);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
}
