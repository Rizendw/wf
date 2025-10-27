package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class  EducationDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String schoolName;
    private Integer graduationYear;
    private Integer graduationMonth;
    private String fieldOfStudy;
    private String degree;
    private Integer gradePercentage;
//    @OneToOne(mappedBy = "educationDetail")
//    private UserProfile userProfile;
}
