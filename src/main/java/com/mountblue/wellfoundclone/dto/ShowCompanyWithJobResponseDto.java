package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Location;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShowCompanyWithJobResponseDto {
    private Long id;
    private String title;
    private String companyUrl;
    private String onLine;
    private String logoUrl;
    private String companySize;
    private String location;
    private Set<ShowJobDetailsResponseDto> jobs;

    public static ShowCompanyWithJobResponseDto from(Company company) {
        if (company == null) return null;

        ShowCompanyWithJobResponseDto dto = new ShowCompanyWithJobResponseDto();
        dto.setId(company.getId());
        dto.setTitle(company.getCompanyName());
        dto.setOnLine(".");
        dto.setLogoUrl(company.getLogoUrl());
        dto.setCompanySize(company.getNumEmployees());
        dto.setCompanyUrl(company.getWebsite());

        // --- Company location (first one if multiple) ---
        String locationName = "";
        if (company.getLocations() != null && !company.getLocations().isEmpty()) {
            Location loc = company.getLocations().iterator().next();
            locationName = (loc.getCityName() == null ? "" : loc.getCityName())
                    + ", " + (loc.getCountryName() == null ? "" : loc.getCountryName());
        }
        dto.setLocation(locationName);

        // --- Convert JobDetails -> ShowJobDetailsResponseDto ---
        Set<ShowJobDetailsResponseDto> jobDtos = new HashSet<>();
        if (company.getJobPostings() != null) {
            for (JobDetails job : company.getJobPostings()) {
                jobDtos.add(ShowJobDetailsResponseDto.from(job));
            }
        }
        dto.setJobs(jobDtos);

        return dto;
    }
}


