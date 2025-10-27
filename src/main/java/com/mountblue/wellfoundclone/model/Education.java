package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.Instant;
import java.time.YearMonth;

@Entity
@Table(name = "education")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "College name is required")
    @Column(nullable = false)
    private String college;

    //@Pattern(regexp = "^(0[1-9]|1[0-2])/\\d{4}$", message = "Graduation must be in MM/yyyy format")
    @Column(name = "graduation_date", length = 7)
    private YearMonth graduationDate;

    private String degreeType;
    private String major;

    private Double gpa;
    private Double maxGpa;

    /**
     * Many education entries belong to one JobSeekerProfile.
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
