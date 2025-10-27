package com.mountblue.wellfoundclone.dto;

//import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Skill;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobRequestDto {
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
    private Set<String> preferredLocation;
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
    private Set<String> skills;
    private String city;
    private String country;
    private String state;
}
