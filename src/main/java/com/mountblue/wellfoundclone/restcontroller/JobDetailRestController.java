package com.mountblue.wellfoundclone.restcontroller;

import com.mountblue.wellfoundclone.dto.JobDetailResponseDto;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.User;
import com.mountblue.wellfoundclone.service.JobDetailsService;
import com.mountblue.wellfoundclone.service.JobSeekerProfileService;
import com.mountblue.wellfoundclone.service.UserService;
import com.mountblue.wellfoundclone.specification.JobSpecification;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/jobs")
public class JobDetailRestController {
    private final JobDetailsService jobDetailsService;
    private final JobSeekerProfileService jobSeekerProfileService;
    private final UserService userService;

    public JobDetailRestController(JobDetailsService jobDetailsService, JobSeekerProfileService jobSeekerProfileService, UserService userService) {
        this.jobDetailsService = jobDetailsService;
        this.jobSeekerProfileService = jobSeekerProfileService;
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> jobById(@PathVariable Long id) {
        JobDetails job = jobDetailsService.getJobDetailsById(id);
        if (job == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        // TODO: compute these booleans per your logic
        boolean profileComplete = false;
        boolean missingSkills = true;
        boolean missingResume = false;
        boolean missingExperience = false;
        JobDetailResponseDto jobDto = JobDetailResponseDto.toJobDetailResponseDto(job);

        Map<String, Object> body = Map.of(
                "job", jobDto,
                "profileComplete", profileComplete,
                "missingSkills", missingSkills,
                "missingResume", missingResume,
                "missingExperience", missingExperience
        );

        return ResponseEntity.ok(body);
    }

    @GetMapping("")
    public ResponseEntity<List<JobDetailResponseDto>> filterJobs(
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer postedWithinDays,
            @RequestParam(defaultValue = "desc") String sortOrder
    ) {
        List<Specification<JobDetails>> filters = new ArrayList<>();

        if (company != null && !company.isBlank()) filters.add(JobSpecification.companyNameContains(company));
        if (location != null && !location.isBlank()) filters.add(JobSpecification.locationContains(location));
        if (postedWithinDays != null) filters.add(JobSpecification.postedWithinDays(postedWithinDays));

        Specification<JobDetails> finalSpec = Specification.allOf(filters);

        Sort sort = Sort.by("createdAt");
        sort = sortOrder.equalsIgnoreCase("asc") ? sort.ascending() : sort.descending();

        List<JobDetails> jobs = jobDetailsService.findFilteredJobs(finalSpec, sort);
        List<JobDetailResponseDto> response = jobs.stream()
                .map(JobDetailResponseDto::toJobDetailResponseDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/save")
    public ResponseEntity<Void> saveJob(@PathVariable Long id, Principal principal) {
        if(principal == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        else {
            User user = userService.getuserByEmail(principal.getName());
            if(user == null || user.getJobSeekerProfile() == null){
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }
            Long seekerProfileId = user.getJobSeekerProfile().getId();
            jobSeekerProfileService.saveJob(seekerProfileId,id);
            return ResponseEntity.ok().build();
        }
    }

}

