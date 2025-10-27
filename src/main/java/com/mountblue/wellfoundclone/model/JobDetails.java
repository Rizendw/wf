package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class JobDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @ManyToMany
    @JoinTable(name = "job_skills",
            joinColumns = @JoinColumn(name = "job_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id"))
    private Set<Skill> skills;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @OneToMany(mappedBy = "jobDetails", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<JobApplication> applications;

    @ManyToMany(mappedBy = "savedJobs")
    private Set<JobSeekerProfile> savedBy = new HashSet<>();


    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
