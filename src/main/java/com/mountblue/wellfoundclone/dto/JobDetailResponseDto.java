package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Location;
import com.mountblue.wellfoundclone.model.Skill;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class JobDetailResponseDto {
    private Long id;
    private String jobTitle;
    private String jobDescription;
    private String jobPositionType;
    private String primaryRole;
    private Double workExperience;
    private Boolean isRelocationAllowed;
    private Boolean relocationAssistance;
    private Boolean offerVisaSponsorship;
    private String remotePolicy;
    private Boolean allowAnyLocation;
    private String preferredLocation;
    private Boolean remoteCulture;
    private String timeZone;
    private String startCollaborationTime;
    private String endCollaborationTime;
    private String currency;
    private Integer minSalaryRange;
    private Integer maxSalaryRange;
    private Double minEquity;
    private Double maxEquity;
    private String primaryRecruitingContact;
    private Set<String> subscriber;
    private Set<String> coworkers;
    private String companySize;
    private Company company;
    private Set<Skill> skills;
    private Location location;

    public static JobDetailResponseDto toJobDetailResponseDto(JobDetails job){
        JobDetailResponseDto j = new JobDetailResponseDto();
        j.setId(job.getId());
        j.setJobTitle(job.getJobTitle());
        j.setJobDescription(job.getJobDescription());
        j.setJobPositionType(job.getJobPositionType());
        j.setPrimaryRole(job.getPrimaryRole());
        j.setWorkExperience(job.getWorkExperience());
        j.setIsRelocationAllowed(job.getIsRelocationAllowed());
        j.setRelocationAssistance(job.getRelocationAssistance());
        j.setOfferVisaSponsorship(job.getOfferVisaSponsorship());
        j.setRemotePolicy(job.getRemotePolicy());
        j.setAllowAnyLocation(job.getAllowAnyLocation());
        j.setPreferredLocation(job.getPreferredLocation());
        j.setRemoteCulture(job.getRemoteCulture());
        j.setTimeZone(job.getTimeZone());
        j.setStartCollaborationTime(job.getStartCollaborationTime());
        j.setEndCollaborationTime(job.getEndCollaborationTime());
        j.setCurrency(job.getCurrency());
        j.setMinSalaryRange(job.getMinSalaryRange());
        j.setMaxSalaryRange(job.getMaxSalaryRange());
        j.setMinEquity(job.getMinEquity());
        j.setMaxEquity(job.getMaxEquity());
        j.setPrimaryRecruitingContact(job.getPrimaryRecruitingContact());
        j.setSubscriber(job.getSubscriber());
        j.setCoworkers(job.getCoworkers());
        j.setCompanySize(job.getCompanySize());
        j.setCompany(job.getCompany());
        j.setSkills(job.getSkills());
        j.setLocation(job.getLocation());

        return j;
    }
}
