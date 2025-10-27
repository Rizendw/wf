package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.dto.*;
import com.mountblue.wellfoundclone.model.JobSeekerProfile;

import java.util.List;
import java.util.Optional;

public interface JobSeekerProfileService {

    Optional<JobSeekerProfile> findById(Long id);
    JobSeekerProfile saveOrUpdate(JobSeekerProfile profile);

    void saveJob(Long seekerId, Long jobId);

    JobSeekerProfileDto convertToDto(JobSeekerProfile entity);
    JobSeekerProfile convertToEntity(JobSeekerProfileDto dto, JobSeekerProfile existing);
    SocialLinkDto addSocialLink(SocialLinkDto dto);
    void deleteSocialLink(Long linkId);
    List<SocialLinkDto> getSocialLinksByProfileId(Long profileId);
    ExperienceDto addExperience(ExperienceDto experienceDto);
    ExperienceDto updateExperience(Long id, ExperienceDto experienceDto);
    void deleteExperience(Long id);
    List<ExperienceDto> getExperiencesByProfileId(Long profileId);
    EducationDto addEducation(EducationDto educationDto);
    EducationDto updateEducation(Long id, EducationDto educationDto);
    void deleteEducation(Long id);
    List<EducationDto> getEducationsByProfileId(Long profileId);
    Optional<JobSeekerProfile> findByEmail(String email);
    JobSeekerProfile createEmptyProfile(String email);
    JobSeekerProfile createProfileWithEmail(String email);
    JobSeekerProfileDto updateEmploymentStatus(Long id, Boolean currentlyEmployed, Boolean isNewGrad);
    PreferencesDto addOrUpdatePreferences(PreferencesDto preferencesDto);
    PreferencesDto getPreferencesByProfileId(Long profileId);
    CultureCardDto addOrUpdateCultureCard(CultureCardDto dto);
    CultureCardDto getCultureCardByProfileId(Long profileId);


    JobSeekerProfile findJobSeekerProfileById(Long Id);
}

