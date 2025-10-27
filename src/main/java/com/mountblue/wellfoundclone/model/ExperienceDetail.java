package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ExperienceDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String companyName;
    private String role;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    @Column(columnDefinition = "TEXT")
    private String description;
    private Boolean currentlyWorking;

//    @OneToOne(mappedBy = "experienceDetail")
//    private UserProfile userProfile;
}
