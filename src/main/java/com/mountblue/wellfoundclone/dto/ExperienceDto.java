package com.mountblue.wellfoundclone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.time.YearMonth;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperienceDto {
    private Long id;

    @NotBlank(message = "Company is required")
    private String company;

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Start date is required")
    private YearMonth startDate;

    private YearMonth endDate;

    private Boolean isCurrent;

    @Size(max = 1000)
    private String description;

    private Long profileId;
}
