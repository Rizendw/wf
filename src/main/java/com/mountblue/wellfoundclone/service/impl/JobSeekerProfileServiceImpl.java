package com.mountblue.wellfoundclone.service.impl;

import com.mountblue.wellfoundclone.dto.*;
import com.mountblue.wellfoundclone.model.*;
import com.mountblue.wellfoundclone.repository.*;
import com.mountblue.wellfoundclone.service.JobSeekerProfileService;
import com.mountblue.wellfoundclone.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class JobSeekerProfileServiceImpl implements JobSeekerProfileService {

    private final JobSeekerProfileRepository jobSeekerProfileRepository;
    private final SocialLinkRepository socialLinkRepository;
    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final RoleRepository roleRepository;
    private final PreferenceRepository preferenceRepository;
    private final CultureCardRepository cultureCardRepository;
    private final JobDetailRepository jobDetailRepository;
    private final UserService userService;



    @Override
    public Optional<JobSeekerProfile> findById(Long id) {
        return jobSeekerProfileRepository.findById(id);
    }

    @Override
    public JobSeekerProfile saveOrUpdate(JobSeekerProfile profile) {
        if (profile.getId() != null && jobSeekerProfileRepository.existsById(profile.getId())) {
            JobSeekerProfile existing = jobSeekerProfileRepository.findById(profile.getId()).get();
            existing.setName(profile.getName());
            existing.setLocation(profile.getLocation());
            existing.setPrimaryRole(profile.getPrimaryRole());
            existing.setYearsOfExperience(profile.getYearsOfExperience());
            existing.setBio(profile.getBio());
            return jobSeekerProfileRepository.save(existing);
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }
        String email = authentication.getName(); // usually the username or email
        User user = userService.getuserByEmail(email);
        profile.setUser(user);
        return jobSeekerProfileRepository.save(profile);
    }

    @Override
    public SocialLinkDto addSocialLink(SocialLinkDto socialLinkDto) {
        JobSeekerProfile jobSeekerProfile = jobSeekerProfileRepository.findById(socialLinkDto.getProfileId())
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        SocialLink entity = SocialLink.builder()
                .platform(socialLinkDto.getPlatform())
                .url(socialLinkDto.getUrl())
                .jobSeekerProfile(jobSeekerProfile)
                .build();

        SocialLink saved = socialLinkRepository.save(entity);

        return SocialLinkDto.builder()
                .id(saved.getId())
                .platform(saved.getPlatform())
                .url(saved.getUrl())
                .profileId(jobSeekerProfile.getId())
                .build();
    }

    @Override
    public void deleteSocialLink(Long linkId) {
        socialLinkRepository.deleteById(linkId);
    }

    @Override
    public List<SocialLinkDto> getSocialLinksByProfileId(Long profileId) {
        return socialLinkRepository.findAll().stream()
                .filter(link -> link.getJobSeekerProfile().getId().equals(profileId))
                .map(link -> SocialLinkDto.builder()
                        .id(link.getId())
                        .platform(link.getPlatform())
                        .url(link.getUrl())
                        .profileId(profileId)
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public ExperienceDto addExperience(ExperienceDto experienceDto) {
        JobSeekerProfile profile = jobSeekerProfileRepository.findById(experienceDto.getProfileId())
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        Experience experience = Experience.builder()
                .company(experienceDto.getCompany())
                .title(experienceDto.getTitle())
                .startDate(experienceDto.getStartDate())
                .endDate(experienceDto.getEndDate())
                .isCurrent(experienceDto.getIsCurrent())
                .description(experienceDto.getDescription())
                .jobSeekerProfile(profile)
                .build();

        Experience saved = experienceRepository.save(experience);

        return ExperienceDto.builder()
                .id(saved.getId())
                .company(saved.getCompany())
                .title(saved.getTitle())
                .startDate(saved.getStartDate())
                .endDate(saved.getEndDate())
                .isCurrent(saved.getIsCurrent())
                .description(saved.getDescription())
                .profileId(profile.getId())
                .build();
    }

    @Override
    public ExperienceDto updateExperience(Long id, ExperienceDto experienceDto) {
        Experience existing = experienceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Experience not found"));

        existing.setCompany(experienceDto.getCompany());
        existing.setTitle(experienceDto.getTitle());
        existing.setStartDate(experienceDto.getStartDate());
        existing.setEndDate(experienceDto.getEndDate());
        existing.setIsCurrent(experienceDto.getIsCurrent());
        existing.setDescription(experienceDto.getDescription());

        Experience updated = experienceRepository.save(existing);

        return ExperienceDto.builder()
                .id(updated.getId())
                .company(updated.getCompany())
                .title(updated.getTitle())
                .startDate(updated.getStartDate())
                .endDate(updated.getEndDate())
                .isCurrent(updated.getIsCurrent())
                .description(updated.getDescription())
                .profileId(updated.getJobSeekerProfile().getId())
                .build();
    }

    @Override
    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }

    @Override
    public List<ExperienceDto> getExperiencesByProfileId(Long profileId) {
        return experienceRepository.findByJobSeekerProfileId(profileId)
                .stream()
                .map(experience -> ExperienceDto.builder()
                        .id(experience.getId())
                        .company(experience.getCompany())
                        .title(experience.getTitle())
                        .startDate(experience.getStartDate())
                        .endDate(experience.getEndDate())
                        .isCurrent(experience.getIsCurrent())
                        .description(experience.getDescription())
                        .profileId(profileId)
                        .build())
                .toList();
    }

    @Override
    public EducationDto addEducation(EducationDto educationDto) {
        JobSeekerProfile profile = jobSeekerProfileRepository.findById(educationDto.getProfileId())
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        Education education = Education.builder()
                .college(educationDto.getCollege())
                .graduationDate(educationDto.getGraduationDate())
                .degreeType(educationDto.getDegreeType())
                .major(educationDto.getMajor())
                .gpa(educationDto.getGpa())
                .maxGpa(educationDto.getMaxGpa())
                .jobSeekerProfile(profile)
                .build();

        Education saved = educationRepository.save(education);

        return EducationDto.builder()
                .id(saved.getId())
                .college(saved.getCollege())
                .graduationDate(saved.getGraduationDate())
                .degreeType(saved.getDegreeType())
                .major(saved.getMajor())
                .gpa(saved.getGpa())
                .maxGpa(saved.getMaxGpa())
                .profileId(profile.getId())
                .build();
    }

    @Override
    public EducationDto updateEducation(Long id, EducationDto educationDto) {
        Education existing = educationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Education not found"));

        existing.setCollege(educationDto.getCollege());
        existing.setGraduationDate(educationDto.getGraduationDate());
        existing.setDegreeType(educationDto.getDegreeType());
        existing.setMajor(educationDto.getMajor());
        existing.setGpa(educationDto.getGpa());
        existing.setMaxGpa(educationDto.getMaxGpa());

        Education updated = educationRepository.save(existing);

        return EducationDto.builder()
                .id(updated.getId())
                .college(updated.getCollege())
                .graduationDate(updated.getGraduationDate())
                .degreeType(updated.getDegreeType())
                .major(updated.getMajor())
                .gpa(updated.getGpa())
                .maxGpa(updated.getMaxGpa())
                .profileId(updated.getJobSeekerProfile().getId())
                .build();
    }

    @Override
    public void deleteEducation(Long id) {
        educationRepository.deleteById(id);
    }

    @Override
    public List<EducationDto> getEducationsByProfileId(Long profileId) {
        return educationRepository.findByJobSeekerProfileId(profileId)
                .stream()
                .map(education -> EducationDto.builder()
                        .id(education.getId())
                        .college(education.getCollege())
                        .graduationDate(education.getGraduationDate())
                        .degreeType(education.getDegreeType())
                        .major(education.getMajor())
                        .gpa(education.getGpa())
                        .maxGpa(education.getMaxGpa())
                        .profileId(profileId)
                        .build())
                .toList();
    }

    @Override
    public Optional<JobSeekerProfile> findByEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        return jobSeekerProfileRepository.findByEmailIgnoreCase(email.trim());

    }

    @Override
    public JobSeekerProfile createEmptyProfile(String email) {
        JobSeekerProfile profile = new JobSeekerProfile();
        profile.setEmail(email);
        profile.setName("");
        profile.setBio("");
        profile.setCurrentlyEmployed(null);
        profile.setIsNewGrad(null);
        profile.setYearsOfExperience(0);
        return jobSeekerProfileRepository.save(profile);
    }

    @Override
    public JobSeekerProfile createProfileWithEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email must be provided");
        }
        String e = email.trim();
        return jobSeekerProfileRepository.findByEmailIgnoreCase(e)
                .orElseGet(() -> {
                    JobSeekerProfile profile = new JobSeekerProfile();
                    profile.setEmail(e);
                    // set defaults for not-null columns if any (example):
                    // profile.setName(null); // optional
                    profile.setCreatedAt(Instant.now());
                    profile.setUpdatedAt(Instant.now());
                    return jobSeekerProfileRepository.save(profile);
                });
    }

    @Override
    public JobSeekerProfileDto updateEmploymentStatus(Long id, Boolean currentlyEmployed, Boolean isNewGrad) {
        JobSeekerProfile profile = jobSeekerProfileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        if (currentlyEmployed != null)
            profile.setCurrentlyEmployed(currentlyEmployed);

        if (isNewGrad != null)
            profile.setIsNewGrad(isNewGrad);

        JobSeekerProfile updated = jobSeekerProfileRepository.save(profile);

        // map entity → DTO (simplified)
        return JobSeekerProfileDto.builder()
                .id(updated.getId())
                .currentlyEmployed(updated.getCurrentlyEmployed())
                .isNewGrad(updated.getIsNewGrad())
                .build();
    }

    @Override
    public PreferencesDto addOrUpdatePreferences(PreferencesDto preferencesDto) {
        JobSeekerProfile profile = jobSeekerProfileRepository.findById(preferencesDto.getProfileId())
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        Preferences preferences = preferenceRepository.findByJobSeekerProfileId(profile.getId())
                .orElse(new Preferences());

        preferences.setJobTypes(preferencesDto.getJobTypes());
        preferences.setPreferredLocations(preferencesDto.getPreferredLocations());
        preferences.setPreferredCompanySizes(preferencesDto.getPreferredCompanySizes());
        preferences.setDesiredSalary(preferencesDto.getDesiredSalary());
        preferences.setAuthorizedToWork(preferencesDto.getAuthorizedToWork());
        preferences.setOpenToRemote(preferencesDto.getOpenToRemote());
        preferences.setJobSeekerProfile(profile);

        Preferences saved = preferenceRepository.save(preferences);

        return PreferencesDto.builder()
                .id(saved.getId())
                .jobTypes(saved.getJobTypes())
                .preferredLocations(saved.getPreferredLocations())
                .preferredCompanySizes(saved.getPreferredCompanySizes())
                .desiredSalary(saved.getDesiredSalary())
                .authorizedToWork(saved.getAuthorizedToWork())
                .openToRemote(saved.getOpenToRemote())
                .profileId(profile.getId())
                .build();
    }

    @Override
    public PreferencesDto getPreferencesByProfileId(Long profileId) {
        return preferenceRepository.findByJobSeekerProfileId(profileId)
                .map(pref -> PreferencesDto.builder()
                        .id(pref.getId())
                        .jobTypes(pref.getJobTypes())
                        .preferredLocations(pref.getPreferredLocations())
                        .preferredCompanySizes(pref.getPreferredCompanySizes())
                        .desiredSalary(pref.getDesiredSalary())
                        .authorizedToWork(pref.getAuthorizedToWork())
                        .openToRemote(pref.getOpenToRemote())
                        .profileId(profileId)
                        .build())
                .orElse(null);
    }

    @Override
    public CultureCardDto addOrUpdateCultureCard(CultureCardDto dto) {
        JobSeekerProfile profile = jobSeekerProfileRepository.findById(dto.getProfileId())
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));

        CultureCard card = cultureCardRepository.findByJobSeekerProfile_Id(profile.getId())
                .orElse(new CultureCard());

        card.setWorkStyle(dto.getWorkStyle());
        card.setMotivations(dto.getMotivations());
        card.setValues(dto.getValues());
        card.setTechInterests(dto.getTechInterests());
        card.setIdealWorkplaceDescription(dto.getIdealWorkplaceDescription());
        card.setJobSeekerProfile(profile);

        CultureCard saved = cultureCardRepository.save(card);

        return CultureCardDto.builder()
                .id(saved.getId())
                .workStyle(saved.getWorkStyle())
                .motivations(saved.getMotivations())
                .values(saved.getValues())
                .techInterests(saved.getTechInterests())
                .idealWorkplaceDescription(saved.getIdealWorkplaceDescription())
                .profileId(profile.getId())
                .build();
    }

    @Override
    public CultureCardDto getCultureCardByProfileId(Long profileId) {
        return cultureCardRepository.findByJobSeekerProfile_Id(profileId)
                .map(c -> CultureCardDto.builder()
                        .id(c.getId())
                        .workStyle(c.getWorkStyle())
                        .motivations(c.getMotivations())
                        .values(c.getValues())
                        .techInterests(c.getTechInterests())
                        .idealWorkplaceDescription(c.getIdealWorkplaceDescription())
                        .profileId(profileId)
                        .build())
                .orElse(null);
    }

    @Override
    public void saveJob(Long seekerId, Long jobId) {
        JobSeekerProfile seeker = jobSeekerProfileRepository.findById(seekerId).orElseThrow();
        JobDetails job = jobDetailRepository.findById(jobId).orElseThrow();
        seeker.getSavedJobs().add(job);
        jobSeekerProfileRepository.save(seeker);
    }


    @Override
    public JobSeekerProfileDto convertToDto(JobSeekerProfile entity) {
        JobSeekerProfileDto jobSeekerProfileDto = JobSeekerProfileDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .location(entity.getLocation())
                .yearsOfExperience(entity.getYearsOfExperience())
                .bio(entity.getBio())
                .currentlyEmployed(entity.getCurrentlyEmployed())
                .isNewGrad(entity.getIsNewGrad())
                .build();

        // --- Primary Role ---
        if (entity.getPrimaryRole() != null) {
            jobSeekerProfileDto.setPrimaryRoleId(entity.getPrimaryRole().getId());
            jobSeekerProfileDto.setPrimaryRoleName(entity.getPrimaryRole().getName());
        }

        // --- Open To Roles ---
        if (entity.getOpenToRoles() != null && !entity.getOpenToRoles().isEmpty()) {
            jobSeekerProfileDto.setOpenToRoleIds(
                    entity.getOpenToRoles().stream()
                            .map(Role::getId)
                            .toList()
            );
            jobSeekerProfileDto.setOpenToRoleNames(
                    entity.getOpenToRoles().stream()
                            .map(Role::getName)
                            .toList()
            );
        }

        return jobSeekerProfileDto;
    }

    @Override
    public JobSeekerProfile convertToEntity(JobSeekerProfileDto dto, JobSeekerProfile existing) {
        JobSeekerProfile profile = (existing != null) ? existing : new JobSeekerProfile();
        profile.setName(dto.getName());
        profile.setEmail(dto.getEmail());//need  view
        profile.setLocation(dto.getLocation());
        profile.setYearsOfExperience(dto.getYearsOfExperience());
        profile.setBio(dto.getBio());

        if (dto.getPrimaryRoleId() != null) {
            // ID-based
            Role primary = roleRepository.findById(dto.getPrimaryRoleId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid primary role ID: " + dto.getPrimaryRoleId()));
            profile.setPrimaryRole(primary);

        } else if (dto.getPrimaryRoleName() != null && !dto.getPrimaryRoleName().isBlank()) {
            // Name-based
            Role primary = roleRepository.findByNameIgnoreCase(dto.getPrimaryRoleName())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid primary role name: " + dto.getPrimaryRoleName()));
            profile.setPrimaryRole(primary);

        } else {
            profile.setPrimaryRole(null);
        }

        if (dto.getOpenToRoleIds() != null && !dto.getOpenToRoleIds().isEmpty()) {
            profile.setOpenToRoles(roleRepository.findAllById(dto.getOpenToRoleIds()));

        } else if (dto.getOpenToRoleNames() != null && !dto.getOpenToRoleNames().isEmpty()) {
            profile.setOpenToRoles(roleRepository.findByNameInIgnoreCase(dto.getOpenToRoleNames()));

        } else {
            profile.setOpenToRoles(new ArrayList<>());
        }


        return profile;


    }

    @Override
    public JobSeekerProfile findJobSeekerProfileById(Long Id) {
        return jobSeekerProfileRepository.findById(Id).orElse(null);
   }

}
