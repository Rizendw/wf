//package com.mountblue.wellfoundclone.model;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.NotBlank;
//import lombok.*;
//import org.springframework.data.annotation.CreatedDate;
//import org.springframework.data.annotation.LastModifiedDate;
//import org.springframework.data.jpa.domain.support.AuditingEntityListener;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Getter
//@Builder
//@Setter
//@NoArgsConstructor
//@EntityListeners(AuditingEntityListener.class)
//@AllArgsConstructor
//public class UserProfile {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NotBlank(message = "Name is required")
//    @Column(nullable = false)
//    private String name;
//
//    private String email;
//
//    private Long phoneNumber;
//
//    @NotBlank(message = "Location is required")
//    private String location;
//
//    private String headLine;
//
//    @Column(columnDefinition = "TEXT")
//    private String bio;
//
//    @Column(columnDefinition = "TEXT")
//    private String achievements;
//
//    @Column(columnDefinition = "TEXT")
//    private String describeLookingFor;
//    private String pronouns;
//    private String gender;
//    private String desiredJobTitle;
//    private Integer experienceInYears;
//    private String availabilityStatus;
//    private Integer desiredSalaryMin;
//    private Integer desiredSalaryMax;
//    private String desiredCurrency;
//    private Boolean willingToRelocate;
//    private String portfolioUrl;
//    private String resumeUrl;
//    private String githubUrl;
//    private String linkedinUrl;
//    private String twitterUrl;
//
//    @CreatedDate
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
//    @LastModifiedDate
//    private LocalDateTime updatedAt;
//
//    private Boolean requireSponsorship;
//    private Boolean legallyAuthorizedToWork;
//
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "current_location_id")
//    private Location  currentLocation;
//
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "preferred_location_id")
//    private Location  preferredLocation;
//
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "experience_detail_id")
//    private ExperienceDetail experienceDetail;
//
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "education_detail_id")
//    private EducationDetail educationDetail;
//
//
//}
