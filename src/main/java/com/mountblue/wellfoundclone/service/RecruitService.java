package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.dto.CreateJobRequestDto;
import com.mountblue.wellfoundclone.model.*;
import com.mountblue.wellfoundclone.repository.JobDetailRepository;
import com.mountblue.wellfoundclone.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

import static org.apache.commons.lang3.Validate.notBlank;

@Service
public class RecruitService {
    private final LocationService locationService;
    private final CompanyService companyService;
    private final JobDetailRepository jobDetailRepository;
    private final SkillService skillService;

    @Autowired
    public RecruitService(LocationService locationService, CompanyService companyService, JobDetailRepository jobDetailRepository, SkillService skillService) {
        this.locationService = locationService;
        this.companyService = companyService;
        this.jobDetailRepository = jobDetailRepository;
        this.skillService = skillService;
    }

    public JobDetails createJob(CreateJobRequestDto createJobRequestDto, Long companyId) {
        Company company = companyService.getCompanyById(companyId);
        if(company == null){
            return null;
        }
        JobDetails jobDetails = new JobDetails();
        jobDetails.setCompany(company);
        jobDetails.setJobTitle(createJobRequestDto.getJobTitle());
        jobDetails.setJobDescription(createJobRequestDto.getJobDescription());
        jobDetails.setJobPositionType(createJobRequestDto.getJobPositionType());
        jobDetails.setPrimaryRole(createJobRequestDto.getPrimaryRole());
        jobDetails.setWorkExperience(createJobRequestDto.getWorkExperience());
        jobDetails.setOfferVisaSponsorship(createJobRequestDto.getOfferVisaSponsorship());
        jobDetails.setIsRelocationAllowed(createJobRequestDto.getIsRelocationAllowed());
        jobDetails.setRelocationAssistance(createJobRequestDto.getRelocationAssistance());
        jobDetails.setRemotePolicy(createJobRequestDto.getRemotePolicy());
        jobDetails.setRemoteCulture(createJobRequestDto.getRemoteCulture());
        jobDetails.setAllowAnyLocation(createJobRequestDto.getAllowAnyLocation());

        if ((createJobRequestDto.getAllowAnyLocation()==false) && createJobRequestDto.getPreferredLocation() != null) {
            // If your JobDetails stores a text list:
            jobDetails.setPreferredLocation(jobDetails.getPreferredLocation()); // Set<String> directly
            // If you instead store normalized Location entities, resolve them here similarly to HQ location (below).
        }

        jobDetails.setTimeZone(createJobRequestDto.getTimeZone());
        jobDetails.setStartCollaborationTime(createJobRequestDto.getStartCollaborationTime());
        jobDetails.setEndCollaborationTime(createJobRequestDto.getEndCollaborationTime());

        jobDetails.setCurrency(createJobRequestDto.getCurrency());
        jobDetails.setMinSalaryRange(createJobRequestDto.getMinSalaryRange());
        jobDetails.setMaxSalaryRange(createJobRequestDto.getMaxSalaryRange());
        jobDetails.setMinEquity(createJobRequestDto.getMinEquity());
        jobDetails.setMaxEquity(createJobRequestDto.getMaxEquity());

        jobDetails.setPrimaryRecruitingContact(createJobRequestDto.getPrimaryRecruitingContact());
        jobDetails.setSubscriber(createJobRequestDto.getSubscriber());
        jobDetails.setCoworkers(createJobRequestDto.getCoworkers());

        jobDetails.setCompanySize(createJobRequestDto.getCompanySize());

        jobDetails.setLocation(locationService.saveLocation(createJobRequestDto.getCity(), createJobRequestDto.getState(), createJobRequestDto.getCountry()));

        Set<Skill> skills = skillService.save(createJobRequestDto.getSkills());

        jobDetails.setSkills(skills);

        return jobDetailRepository.save(jobDetails);
    }

    public JobDetails findByJobId(Long jobId) {
        return jobDetailRepository.findById(jobId).orElse(null);
    }
}