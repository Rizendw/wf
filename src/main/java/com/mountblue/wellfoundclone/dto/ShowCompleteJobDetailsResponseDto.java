package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Location;
import com.mountblue.wellfoundclone.model.Skill;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShowCompleteJobDetailsResponseDto {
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
    private String companySize;
    private String location;
    private Set<String> skills;
    private String companyName;
    private String companyLogoUrl;

    public static ShowCompleteJobDetailsResponseDto from(JobDetails job) {
        if (job == null) return null;

        ShowCompleteJobDetailsResponseDto dto = new ShowCompleteJobDetailsResponseDto();

        // --- Job basic info ---
        dto.setId(job.getId());
        dto.setJobTitle(job.getJobTitle());
        dto.setJobDescription(job.getJobDescription());
        dto.setJobPositionType(job.getJobPositionType());
        dto.setPrimaryRole(job.getPrimaryRole());
        dto.setWorkExperience(job.getWorkExperience());
        dto.setIsRelocationAllowed(job.getIsRelocationAllowed());
        dto.setRelocationAssistance(job.getRelocationAssistance());
        dto.setOfferVisaSponsorship(job.getOfferVisaSponsorship());
        dto.setRemotePolicy(job.getRemotePolicy());
        dto.setAllowAnyLocation(job.getAllowAnyLocation());
        dto.setPreferredLocation(job.getPreferredLocation());
        dto.setRemoteCulture(job.getRemoteCulture());
        dto.setTimeZone(job.getTimeZone());
        dto.setStartCollaborationTime(job.getStartCollaborationTime());
        dto.setEndCollaborationTime(job.getEndCollaborationTime());
        dto.setCurrency(job.getCurrency());
        dto.setMinSalaryRange(job.getMinSalaryRange());
        dto.setMaxSalaryRange(job.getMaxSalaryRange());
        dto.setMinEquity(job.getMinEquity());
        dto.setMaxEquity(job.getMaxEquity());
        dto.setPrimaryRecruitingContact(job.getPrimaryRecruitingContact());
        dto.setCompanySize(job.getCompanySize());

        // --- Location ---
        String loc = "";
        if (job.getLocation() != null) {
            Location l = job.getLocation();
            loc = safe(l.getCityName()) + ", " + safe(l.getStateName()) + ", " + safe(l.getCountryName());
        }
        dto.setLocation(loc);

        // --- Skills ---
        Set<String> skillNames = new HashSet<>();
        if (job.getSkills() != null) {
            for (Skill s : job.getSkills()) {
                if (s != null && s.getName() != null) {
                    skillNames.add(s.getName());
                }
            }
        }
        dto.setSkills(skillNames);

        // --- Company info ---
        Company company = job.getCompany();
        if (company != null) {
            dto.setCompanyName(company.getCompanyName());
            dto.setCompanyLogoUrl(company.getLogoUrl());
        }

        return dto;
    }

    private static String safe(String s) {
        return (s == null) ? "" : s.trim();
    }
}


