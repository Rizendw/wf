package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "job_seeker_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobSeekerProfile {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//
//    @NotBlank(message = "Name is required")
//    @Column(nullable = false)
    private String name;

//    @Email
//    @Column(nullable = false, unique = true)
    private String email;

//    @NotBlank(message = "Location is required")
    private String location;

    @ManyToOne(fetch = FetchType.LAZY)//need to change to eager when in production
    @JoinColumn(name = "primary_role_id")
    private Role primaryRole;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "profile_open_roles",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> openToRoles = new ArrayList<>();

    private Boolean currentlyEmployed;
    private Boolean isNewGrad;


//    @NotNull(message = "Years of experience is required")
//    @Min(0)
    @Column(name = "years_experience")
    private Integer yearsOfExperience;

    @Size(max = 200, message = "Bio can be at most 200 characters")
    private String bio;

    // Embedded: profile photo metadata (Cloudinary)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "profile", cascade = CascadeType.ALL)
    private ProfilePhoto profilePhoto;

    // One user can have multiple social links
    @OneToMany(mappedBy = "jobSeekerProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SocialLink> socialLinks;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "profile_skills",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "saved_jobs",
            joinColumns = @JoinColumn(name = "seeker_id"),
            inverseJoinColumns = @JoinColumn(name = "job_id"))
    private Set<JobDetails> savedJobs = new HashSet<>();


    @OneToMany(mappedBy = "jobSeekerProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Experience> experiences = new ArrayList<>();

    @OneToMany(mappedBy = "jobSeekerProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Education> educations;

    @OneToOne(mappedBy = "jobSeekerProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private Preferences preferences;

    @OneToOne(mappedBy = "jobSeekerProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private CultureCard cultureCard;

    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<JobApplication> jobApplication;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;



    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PrePersist
    private void onCreate() {
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    private void onUpdate() {
        this.updatedAt = Instant.now();
    }
}

