package com.mountblue.wellfoundclone.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PreferencesDto {

    private Long id;
    private List<String> jobTypes;
    private List<String> preferredLocations;
    private List<String> preferredCompanySizes;
    private Integer desiredSalary;
    private Boolean authorizedToWork;
    private Boolean openToRemote;
    private Long profileId;
}
