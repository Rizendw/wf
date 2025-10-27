package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "social_link")
public class SocialLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String platform;   // "LinkedIn", "GitHub", "Twitter", etc.

    @NotBlank
   // @Pattern(regexp = "https?://.*", message = "URL must be valid and start with http/https")
    private String url;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "profile_id", nullable = false)
//    private JobSeekerProfile profile;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "job_seeker_profile_id", nullable = false)
    private JobSeekerProfile jobSeekerProfile;

}