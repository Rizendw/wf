package com.mountblue.wellfoundclone.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobSeekerProfileDto {

    private Long id;  // null for create, non-null for update

    //@NotBlank(message = "Name is required")
    private String name;

//    @Email(message = "Email should be valid")
//    @NotBlank(message = "Email is required")
    private String email;

    @Size(max = 160, message = "Bio can be at most 160 characters")
    private String bio;

//    @NotBlank(message = "Location is required")
    private String location;

//    @NotNull(message = "Years of experience is required")
//    @Min(0)
    private Integer yearsOfExperience;

    private Long primaryRoleId;

    private List<Long> openToRoleIds;

    private String primaryRoleName;

    private List<String> openToRoleNames;

    private Boolean currentlyEmployed;

    private Boolean isNewGrad;

}



/**
 * Data Transfer Object for creating/updating profile basic info.
 * Keeps validation logic away from JPA entities.
 */