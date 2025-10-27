package com.mountblue.wellfoundclone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.YearMonth;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationDto {

    private Long id;

    @NotBlank(message = "College name is required")
    private String college;

    @NotNull(message = "Graduation date is required")
    private YearMonth graduationDate;

    private String degreeType;

    private String major;

    private Double gpa;

    private Double maxGpa;

    private Long profileId;
}
