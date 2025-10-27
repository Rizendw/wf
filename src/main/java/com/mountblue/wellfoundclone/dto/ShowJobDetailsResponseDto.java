package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.JobDetails;
import com.mountblue.wellfoundclone.model.Skill;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShowJobDetailsResponseDto {
    private Long id;
    private String title;
    private Set<String> skills;
    private String workType;      // e.g., "In office" / "Remote"
    private String location;
    private Integer minSalary;
    private Integer maxSalary;
    private Double minEquity;     // nullable
    private Double maxEquity;     // nullable
    private String applyUrl;

    public static ShowJobDetailsResponseDto from(JobDetails job) {
        if (job == null) return null;

        ShowJobDetailsResponseDto dto = new ShowJobDetailsResponseDto();
        dto.setId(job.getId());
        dto.setTitle(job.getJobTitle());

        // --- Simple skill names ---
        Set<String> skillNames = new HashSet<>();
        if (job.getSkills() != null) {
            for (Skill skill : job.getSkills()) {
                if (skill != null && skill.getName() != null) {
                    skillNames.add(skill.getName());
                }
            }
        }
        dto.setSkills(skillNames);

        // --- Work type ---
        String workType = "In office";
        if (Boolean.TRUE.equals(job.getAllowAnyLocation())) {
            workType = "Remote";
        } else if (job.getRemotePolicy() != null) {
            workType = job.getRemotePolicy();
        }
        dto.setWorkType(workType);

        // --- Location ---
        String location = "";
        if (job.getLocation() != null) {
            location = (job.getLocation().getCityName() == null ? "" : job.getLocation().getCityName())
                    + ", " + (job.getLocation().getCountryName() == null ? "" : job.getLocation().getCountryName());
        }
        dto.setLocation(location);

        // --- Salary & equity ---
        dto.setMinSalary(job.getMinSalaryRange());
        dto.setMaxSalary(job.getMaxSalaryRange());
        dto.setMinEquity(job.getMinEquity());
        dto.setMaxEquity(job.getMaxEquity());

        // --- Apply URL ---
        dto.setApplyUrl("/jobs/" + job.getId() + "/apply");

        return dto;
    }


}
