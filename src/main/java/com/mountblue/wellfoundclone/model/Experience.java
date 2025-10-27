package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.time.YearMonth;

@Entity
@Table(name = "experience")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Company name is required")
    @Column(nullable = false)
    private String company;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    @Column(columnDefinition = "TEXT")
    private String description;

    @PastOrPresent(message = "Start date cannot be in the future")
    @Column(name = "start_date", nullable = false, length = 7)
    private YearMonth startDate;

    @Column(name = "end_date", length = 7)
    private YearMonth endDate;

    @Column(name = "is_current", nullable = false)
    private Boolean isCurrent;

    /**
     * Many experiences belong to one JobSeekerProfile.
     * We use @ManyToOne because a single profile can have multiple experiences,
     * but each experience belongs to exactly one profile.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_seeker_profile_id", nullable = false)
    private JobSeekerProfile jobSeekerProfile;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
