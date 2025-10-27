package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.dto.EducationDto;
import com.mountblue.wellfoundclone.dto.ExperienceDto;
import com.mountblue.wellfoundclone.dto.JobSeekerProfileDto;
import com.mountblue.wellfoundclone.dto.SocialLinkDto;
import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import com.mountblue.wellfoundclone.model.ProfilePhoto;
import com.mountblue.wellfoundclone.model.Role;
import com.mountblue.wellfoundclone.repository.RoleRepository;
import com.mountblue.wellfoundclone.service.CloudinaryService;
import com.mountblue.wellfoundclone.service.JobSeekerProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final JobSeekerProfileService jobSeekerProfileService;
    private final CloudinaryService cloudinaryService;
    private final RoleRepository roleRepository;

    @GetMapping("/show-form")
    public String createUserDetailForm(){
        return "create-user-form";
    }

    @PostMapping("/edit")
    public String editProfile() {
        return "editProfile";
    }

    @GetMapping("/edit")
    public String editProfileForm(Model model) {

        var profileOpt = jobSeekerProfileService.findById(1L); // Dummy user id for dev/testing

        JobSeekerProfileDto jobSeekerProfileDto = profileOpt
                .map(jobSeekerProfileService::convertToDto)
                .orElse(new JobSeekerProfileDto());

        Long profileId = jobSeekerProfileDto.getId();

        List<SocialLinkDto> links = (profileId != null)
                ? jobSeekerProfileService.getSocialLinksByProfileId(profileId)
                : List.of();

        List<ExperienceDto> experiences = (profileId != null)
                ? jobSeekerProfileService.getExperiencesByProfileId(profileId)
                : List.of();

        List<EducationDto> educations = (profileId != null)
                ? jobSeekerProfileService.getEducationsByProfileId(profileId)
                : List.of();

        List<Role> allRoles = roleRepository.findAll(); //ready to use in the dropdown
        model.addAttribute("roles", allRoles);

        model.addAttribute("profileDto", jobSeekerProfileDto);
        model.addAttribute("socialLinkDto", new SocialLinkDto());
        model.addAttribute("experienceDto", new ExperienceDto());
        model.addAttribute("educationDto", new EducationDto());

        model.addAttribute("links", links);
        model.addAttribute("experiences", experiences);
        model.addAttribute("educations", educations);

        return "profile/edit";

    }

    /*
    @PostMapping("/save")
     */

    @PostMapping("/save")
    public String saveProfile(@Valid @ModelAttribute("profileDto") JobSeekerProfileDto profileDto,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            return "profile/edit";
        }

        JobSeekerProfile existing = profileDto.getId() != null
                ? jobSeekerProfileService.findById(profileDto.getId()).orElse(null)
                : null;

        JobSeekerProfile entity = jobSeekerProfileService.convertToEntity(profileDto, existing);
        jobSeekerProfileService.saveOrUpdate(entity);

        model.addAttribute("profileDto", jobSeekerProfileService.convertToDto(entity));
        model.addAttribute("success", "Profile saved successfully!");
        return "profile/edit";
    }

    @PostMapping("/upload-photo")
    public String uploadPhoto(@RequestParam("photo") MultipartFile photo,
                              @RequestParam("profileId") Long profileId,
                              Model model) throws IOException {

        JobSeekerProfile profile = jobSeekerProfileService.findById(profileId)
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));


        var uploadResult = cloudinaryService.uploadImage(photo);

        ProfilePhoto profilePhoto = ProfilePhoto.builder()
                .publicId(uploadResult.get("public_id").toString())
                .secureUrl(uploadResult.get("secure_url").toString())
                .width((Integer) uploadResult.get("width"))
                .height((Integer) uploadResult.get("height"))
                .profile(profile)
                .build();

        profile.setProfilePhoto(profilePhoto);
        jobSeekerProfileService.saveOrUpdate(profile);


        model.addAttribute("profileDto", jobSeekerProfileService.convertToDto(profile));
        model.addAttribute("success", "Photo uploaded successfully.");
        return "redirect:/profile/edit";
    }
    @PostMapping("/social-link/add")
    public String addSocialLink(@Valid @ModelAttribute("socialLinkDto") SocialLinkDto socialLinkDto,
                                BindingResult result,
                                Model model) {

        if (result.hasErrors()) {
            model.addAttribute("links", jobSeekerProfileService.getSocialLinksByProfileId(socialLinkDto.getProfileId()));
            return "profile/edit";
        }

        jobSeekerProfileService.addSocialLink(socialLinkDto);
        model.addAttribute("profileDto",
                jobSeekerProfileService.convertToDto(
                        jobSeekerProfileService.findById(socialLinkDto.getProfileId()).get()));
        model.addAttribute("links", jobSeekerProfileService.getSocialLinksByProfileId(socialLinkDto.getProfileId()));
        model.addAttribute("socialLinkDto", new SocialLinkDto());
        model.addAttribute("success", "Social link added successfully.");
        return "profile/edit";
    }

    @PostMapping("/social-link/delete/{id}")
    public String deleteSocialLink(@PathVariable("id") Long id,
                                   @RequestParam("profileId") Long profileId,
                                   Model model) {
        jobSeekerProfileService.deleteSocialLink(id);
        model.addAttribute("profileDto",
                jobSeekerProfileService.convertToDto(
                        jobSeekerProfileService.findById(profileId).get()));
        model.addAttribute("links", jobSeekerProfileService.getSocialLinksByProfileId(profileId));
        model.addAttribute("socialLinkDto", new SocialLinkDto());
        model.addAttribute("success", "Link deleted.");
        return "profile/edit";
    }

    @PostMapping("/experience/add")
    @ResponseBody
    public ExperienceDto addExperience(@Valid @RequestBody ExperienceDto experienceDto) {
        return jobSeekerProfileService.addExperience(experienceDto);
    }

    @PutMapping("/experience/{id}")
    @ResponseBody
    public ExperienceDto updateExperience(@PathVariable Long id, @Valid @RequestBody ExperienceDto experienceDto) {
        return jobSeekerProfileService.updateExperience(id, experienceDto);
    }

    @DeleteMapping("/experience/{id}")
    @ResponseBody
    public void deleteExperience(@PathVariable Long id) {
        jobSeekerProfileService.deleteExperience(id);
    }

    @GetMapping("/experience/{profileId}")
    @ResponseBody
    public List<ExperienceDto> getExperiences(@PathVariable Long profileId) {
        return jobSeekerProfileService.getExperiencesByProfileId(profileId);
    }

    @PostMapping("/education/add")
    @ResponseBody
    public EducationDto addEducation(@Valid @RequestBody EducationDto educationDto) {
        return jobSeekerProfileService.addEducation(educationDto);
    }

    @PutMapping("/education/{id}")
    @ResponseBody
    public EducationDto updateEducation(@PathVariable Long id, @Valid @RequestBody EducationDto educationDto) {
        return jobSeekerProfileService.updateEducation(id, educationDto);
    }

    @DeleteMapping("/education/{id}")
    @ResponseBody
    public void deleteEducation(@PathVariable Long id) {
        jobSeekerProfileService.deleteEducation(id);
    }

    @GetMapping("/education/{profileId}")
    @ResponseBody
    public List<EducationDto> getEducations(@PathVariable Long profileId) {
        return jobSeekerProfileService.getEducationsByProfileId(profileId);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<JobSeekerProfileDto> updateEmploymentStatus(
            @PathVariable Long id,
            @RequestParam(required = false) Boolean currentlyEmployed,
            @RequestParam(required = false) Boolean isNewGrad) {
        return ResponseEntity.ok(jobSeekerProfileService.updateEmploymentStatus(id, currentlyEmployed, isNewGrad));
    }

}
