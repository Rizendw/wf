package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "culture_cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CultureCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String workStyle;

    @ElementCollection
    @CollectionTable(name = "culture_motivations", joinColumns = @JoinColumn(name = "culture_id"))
    @Column(name = "motivation")
    private List<String> motivations;

    @ElementCollection
    @CollectionTable(name = "culture_values", joinColumns = @JoinColumn(name = "culture_id"))
    @Column(name = "value")
    private List<String> values;

    @ElementCollection
    @CollectionTable(name = "culture_tech_interests", joinColumns = @JoinColumn(name = "culture_id"))
    @Column(name = "tech_interest")
    private List<String> techInterests;

    @Column(length = 500)
    private String idealWorkplaceDescription;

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
