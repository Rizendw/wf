package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.dto.CreateJobRequestDto;
import com.mountblue.wellfoundclone.model.ApplicationStatus;
import com.mountblue.wellfoundclone.model.JobApplication;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Skill;
import com.mountblue.wellfoundclone.service.CompanyService;
import com.mountblue.wellfoundclone.service.JobApplicationService;
import com.mountblue.wellfoundclone.service.RecruitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/recruit")
public class RecruitController {
    private final RecruitService recruitService;
    private final CompanyService companyService;
    private final JobApplicationService jobApplicationService;

    public RecruitController(RecruitService recruitService, CompanyService companyService, JobApplicationService jobApplicationService) {
        this.recruitService = recruitService;
        this.companyService = companyService;
        this.jobApplicationService = jobApplicationService;
    }

    @GetMapping("/{companyId}/dashboard")
    public String showRecruitmentPage(@PathVariable Long companyId, Model model){
        if(companyId == null && companyService.getCompanyById(companyId) == null){
            return "redirect:/";
        }
        model.addAttribute("company", companyService.getCompanyById(companyId));
        return "recruit-dashboard";
    }

    @GetMapping("/{companyId}/jobs/new")
    public String showRecruitForm(@PathVariable Long companyId, Model model){
        model.addAttribute("companyId", companyId);
        model.addAttribute("createJobRequestDto", new CreateJobRequestDto());
        return "new-job-form";
    }

    @PostMapping("/{companyId}/jobs/new")
    public String createJob(@ModelAttribute CreateJobRequestDto createJobRequestDto, @PathVariable Long companyId){
        JobDetails jobDetails = recruitService.createJob(createJobRequestDto,companyId);
        if(jobDetails == null){
            return "redirect:/recruit/"+companyId+"/jobs/new?error=true";
        }
        return "redirect:/jobs/"+jobDetails.getId();
    }

    @GetMapping("/jobs/{jobId}/applications")
    public String viewApplicants(@PathVariable Long jobId, Model model) {
        List<JobApplication> applications = jobApplicationService.findByJobId(jobId);

        Map<Long, List<String>> skillMap = new HashMap<>();
        for (JobApplication app : applications) {
            List<String> skillNames = app.getCandidate().getSkills()
                    .stream()
                    .map(Skill::getName)
                    .toList();
            skillMap.put(app.getId(), skillNames);
        }
        model.addAttribute("applications", applications);
        model.addAttribute("applicationSkills", skillMap);
        return "recruit_candidate_application_list";
    }
    @PostMapping("/applications/{id}/shortlist")
    public String shortlist(@PathVariable Long id) {
        jobApplicationService.updateStatus(id, ApplicationStatus.SHORTLISTED);
        return "redirect:/recruit/jobs/" + jobApplicationService.getJobId(id) + "/applications";
    }


}
