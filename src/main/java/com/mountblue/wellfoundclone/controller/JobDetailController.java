package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.dto.JobApplicationRequestDto;
import com.mountblue.wellfoundclone.dto.ShowCompleteJobDetailsResponseDto;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import com.mountblue.wellfoundclone.model.User;
import com.mountblue.wellfoundclone.service.JobApplicationService;
import com.mountblue.wellfoundclone.service.JobDetailsService;
import com.mountblue.wellfoundclone.service.UserService;
import com.mountblue.wellfoundclone.specification.JobSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class JobDetailController {
    private final JobDetailsService jobDetailsService;
    private final UserService userService;
    private final JobApplicationService jobApplicationService;

    @Autowired
    public JobDetailController(JobDetailsService jobDetailsService, UserService userService, JobApplicationService jobApplicationService) {
        this.jobDetailsService = jobDetailsService;
        this.userService = userService;
        this.jobApplicationService = jobApplicationService;
    }

    @GetMapping("/jobs/{id}")
    public String getJobDetailsById(@PathVariable Long id, Model model, Principal principal) {
        boolean alreadyApplied =false;
        JobDetails jobDetails = jobDetailsService.getJobDetailsById(id);

        if (jobDetails != null) {
            if(SecurityContextHolder.getContext().getAuthentication().isAuthenticated() && principal != null){
                Long userId = userService.getuserByEmail(principal.getName()).getId();
                model.addAttribute("userId", userId);
                 alreadyApplied = jobDetailsService.hasUserApplied(id, userId);
            }else{
                model.addAttribute("userId", null);
            }
            ShowCompleteJobDetailsResponseDto jobDto = ShowCompleteJobDetailsResponseDto.from(jobDetails);
            model.addAttribute("job", jobDto);
            model.addAttribute("alreadyApplied", alreadyApplied);
            return "job-detail";
        } else {
            return  "redirect:/error";
        }
    }

    @GetMapping("/dashboard")
    public String showCandidateDashboard(
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer postedWithinDays,
            @RequestParam(defaultValue = "desc") String sort,
            Model model
    ) {
        List<Specification<JobDetails>> filters = new ArrayList<>();

        if (company != null && !company.isBlank()) filters.add(JobSpecification.companyNameContains(company));
        if (location != null && !location.isBlank()) filters.add(JobSpecification.locationContains(location));
        if (postedWithinDays != null) filters.add(JobSpecification.postedWithinDays(postedWithinDays));

        Specification<JobDetails> finalSpec = Specification.allOf(filters);
        Sort sortBy = sort.equalsIgnoreCase("asc") ? Sort.by("createdAt").ascending() : Sort.by("createdAt").descending();

        List<JobDetails> jobs = jobDetailsService.findFilteredJobs(finalSpec, sortBy);
        model.addAttribute("jobs", jobs);
        return "candidate_dashboard";
    }

    @GetMapping("/jobs/{id}/apply")
    public String applyJob(@PathVariable("id") Long id, Principal principal){

        if (principal == null) {
            return  "redirect:/error";
        }
        JobDetails  jobDetails = jobDetailsService.getJobDetailsById(id);
        User user = userService.getuserByEmail(principal.getName());
        JobSeekerProfile jobSeekerProfile = user.getJobSeekerProfile();
        if(jobSeekerProfile == null){
            return "redirect:/profile/show-form";
        }
        Long candidateId = jobSeekerProfile.getId();
        JobApplicationRequestDto jobApplicationRequestDto = new JobApplicationRequestDto();
        jobApplicationRequestDto.setCandidateId(candidateId);
        jobApplicationRequestDto.setJobPostId(jobDetails.getId());
        jobApplicationRequestDto.setApplicationStatus("Active");

        jobApplicationService.applyForJob(jobApplicationRequestDto);

        return "redirect:/jobs/" + id;

    }


}
