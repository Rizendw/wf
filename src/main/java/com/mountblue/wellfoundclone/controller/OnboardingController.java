package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.dto.CreateCompanyRequestDto;
import com.mountblue.wellfoundclone.model.Company;
import com.mountblue.wellfoundclone.repository.RoleRepository;
import com.mountblue.wellfoundclone.service.CompanyService;
import com.mountblue.wellfoundclone.service.CompanyUserService;
import com.mountblue.wellfoundclone.service.JobSeekerProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashSet;
import java.util.List;

@Controller
@RequestMapping("/onboarding")//("jobs/onboarding"), ("/onboarding")
@RequiredArgsConstructor
public class OnboardingController {
    private final CompanyService companyService;
    private final CompanyUserService companyUserService;
    private final JobSeekerProfileService jobSeekerProfileService;
    private final RoleRepository roleRepository;


//    @Autowired
//    public OnboardingController(CompanyService companyService, CompanyUserService companyUserService) {
//        this.companyService = companyService;
//        this.companyUserService = companyUserService;
//    }

    @GetMapping("/showform")
    public String step1() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return "redirect:/login";
        }
        return "onboarding";
    }

    @PostMapping("/save")
    public String handleStep1(@ModelAttribute CreateCompanyRequestDto companyDto, Model model, RedirectAttributes ra) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication==null || !authentication.isAuthenticated()){
            return "redirect:/login";
        }
        Company saved = companyService.createCompany(companyDto,"");
        if(saved == null){
            model.addAttribute("error", "Company with this name already exists.");
            return "onboarding";
        }
        ra.addAttribute("companyId", saved.getId());
        return "redirect:/onboarding/invite";
    }

    @GetMapping("/invite")
    public String step2(@RequestParam Long companyId, Model model) {
        model.addAttribute("companyId", companyId);
        return "team-invite";
    }

    @PostMapping("/invite")
    public String handleStep2(@RequestParam Long companyId,@RequestParam List<String> emails,RedirectAttributes ra) {
        companyUserService.addUserToCompany(companyId, new HashSet<>(emails));
        ra.addAttribute("companyId", companyId);
        return "redirect:/onboarding/recruitment";
    }

    @GetMapping("/recruitment")
    public String recruit(@RequestParam Long companyId, Model model) {
        model.addAttribute("companyId", companyId);
        return "company-success";
    }

    /*
    ================= Job Seeker Onboarding Steps =================
     1. Profile Information
     2. Job Preferences
     3. Culture Fit
     4. Resume Upload (Optional)
     */


//    @GetMapping("/profile")
//    public String startProfileOnboarding(@RequestParam("email") String email, Model model) {
//        // Check if a profile already exists for this email
//        JobSeekerProfileDto existingProfile = jobSeekerProfileService.findByEmail(email)
//                .map(jobSeekerProfileService::convertToDto)
//                .orElseGet(() -> {
//                    JobSeekerProfile newProfile = jobSeekerProfileService.createEmptyProfile(email);
//                    return jobSeekerProfileService.convertToDto(newProfile);
//                });
//
//        List<Role> allRoles = roleRepository.findAll();
//
//        model.addAttribute("profileDto", existingProfile);
//        model.addAttribute("roles", allRoles);
//        return "onboarding/profile";
//    }
//
//    @PostMapping("/profile")
//    public String saveOnboardingProfile(@ModelAttribute("profileDto") JobSeekerProfileDto dto) {
//
//        if (dto.getPrimaryRoleId() == null && dto.getPrimaryRoleName() != null) {
//            Role primary = roleRepository.findByNameIgnoreCase(dto.getPrimaryRoleName())
//                    .orElseGet(() -> roleRepository.save(Role.builder()
//                            .name(dto.getPrimaryRoleName())
//                            .build()));
//            dto.setPrimaryRoleId(primary.getId());
//        }
//
//        if (dto.getOpenToRoleNames() != null && !dto.getOpenToRoleNames().isEmpty()) {
//            List<Role> openRoles = dto.getOpenToRoleNames().stream()
//                    .map(name -> roleRepository.findByNameIgnoreCase(name)
//                            .orElseGet(() -> roleRepository.save(Role.builder()
//                                    .name(name)
//                                    .build())))
//                    .toList();
//            dto.setOpenToRoleIds(openRoles.stream().map(Role::getId).toList());
//        }
//
//        jobSeekerProfileService.saveOrUpdate(
//                jobSeekerProfileService.convertToEntity(dto, null)
//        );
//
//        return "redirect:/jobs/onboarding/preferences";
//    }
//
//    @GetMapping("/preferences")
//    public String showPreferencesForm(@RequestParam("profileId") Long profileId, Model model) {
//
//        PreferencesDto preferencesDto = jobSeekerProfileService.getPreferencesByProfileId(profileId);
//        if (preferencesDto == null) {
//            preferencesDto = new PreferencesDto();
//            preferencesDto.setProfileId(profileId);
//        }
//
//        model.addAttribute("preferencesDto", preferencesDto);
//
//        // pass static lists for dropdowns if needed
//        model.addAttribute("jobTypes", List.of("Full-time", "Part-time", "Contract", "Internship"));
//        model.addAttribute("companySizes", List.of("1-10", "11-50", "51-200", "201-500", "500+"));
//        model.addAttribute("locations", List.of("Remote", "India", "United States", "Europe"));
//
//        return "onboarding/preferences";
//    }
//
//    @PostMapping("/preferences")
//    public String savePreferences(@ModelAttribute("preferencesDto") PreferencesDto preferencesDto) {
//        jobSeekerProfileService.addOrUpdatePreferences(preferencesDto);
//        return "redirect:/jobs/onboarding/culture?profileId=" + preferencesDto.getProfileId();
//    }
//
//    @GetMapping("/culture")
//    public String showCultureForm(@RequestParam("profileId") Long profileId, Model model) {
//
//        CultureCardDto cultureCardDto = jobSeekerProfileService.getCultureCardByProfileId(profileId);
//        if (cultureCardDto == null) {
//            cultureCardDto = new CultureCardDto();
//            cultureCardDto.setProfileId(profileId);
//        }
//
//        model.addAttribute("cultureCardDto", cultureCardDto);
//
//        // Static option lists (you can replace with DB later)
//        model.addAttribute("workStyles", List.of("Collaborative", "Independent"));
//        model.addAttribute("motivations", List.of("Learning new things", "Helping others", "Solving complex problems"));
//        model.addAttribute("values", List.of("Startup", "Corporate", "Creative", "Flexible"));
//        model.addAttribute("techInterests", List.of("Java", "Spring", "React", "Python", "Node.js"));
//
//        return "onboarding/culture";
//    }
//
//    @PostMapping("/culture")
//    public String saveCultureCard(@ModelAttribute("cultureCardDto") CultureCardDto dto) {
//        jobSeekerProfileService.addOrUpdateCultureCard(dto);
//        return "redirect:/jobs/onboarding/resume?profileId=" + dto.getProfileId();
//    }
//
//    @GetMapping("/email_verification")
//    public String emailVerificationForm(@RequestParam(value = "email", required = false) String email,
//                                        Model model) {
//
//        if (email != null && !email.isBlank()) {
//            // find or create profile and redirect to profile edit form
//            JobSeekerProfile profile = jobSeekerProfileService.findByEmail(email)
//                    .orElseGet(() -> jobSeekerProfileService.createProfileWithEmail(email));
//
//            // redirect into the onboarding profile step
//            return "redirect:/jobs/onboarding/profile?profileId=" + profile.getId();
//        }
//
//        // no email provided — show minimal form to enter email
//        model.addAttribute("emailDto", new EmailDto()); // simple DTO for form binding
//        return "onboarding/email_verification";
//    }
//
//    @PostMapping("/email_verification")
//    public String submitEmailVerification(@ModelAttribute EmailDto emailDto) {
//        String email = emailDto.getEmail();
//        JobSeekerProfile profile = jobSeekerProfileService.findByEmail(email)
//                .orElseGet(() -> jobSeekerProfileService.createProfileWithEmail(email));
//
//        return "redirect:/jobs/onboarding/profile?profileId=" + profile.getId();
//    }

}
