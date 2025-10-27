package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Preferences {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection
    @CollectionTable(name = "preference_job_types", joinColumns = @JoinColumn(name = "preference_id"))
    @Column(name = "job_type")
    private List<String> jobTypes;

    @ElementCollection
    @CollectionTable(name = "preference_locations", joinColumns = @JoinColumn(name = "preference_id"))
    @Column(name = "location")
    private List<String> preferredLocations;

    @ElementCollection
    @CollectionTable(name = "preference_company_sizes", joinColumns = @JoinColumn(name = "preference_id"))
    @Column(name = "company_size")
    private List<String> preferredCompanySizes;

    private Integer desiredSalary;

    private Boolean authorizedToWork;

    private Boolean openToRemote;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_seeker_profile_id", nullable = false)
    private JobSeekerProfile jobSeekerProfile;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = Instant.now(); }

}
