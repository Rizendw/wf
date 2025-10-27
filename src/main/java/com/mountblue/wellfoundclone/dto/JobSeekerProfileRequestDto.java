package com.mountblue.wellfoundclone.dto;

import com.mountblue.wellfoundclone.model.JobSeekerProfile;
import com.mountblue.wellfoundclone.model.Role;
import com.mountblue.wellfoundclone.model.SocialLink;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
public class JobSeekerProfileRequestDto {
    private String password;
    private String resumeUrl;
    private String linkedin;
    private String portfolio;
    private String fullName;
    private String email;
    private String phone;
    private String location;
    private String headline;
    private String bio;
    private List<String> roles;
    private String experience;
    private String workType;
    private String stage;
    private List<String> industry;
    private List<String> benefits;

    public static JobSeekerProfile toJobSeekerProfile(JobSeekerProfileRequestDto userDto){
        JobSeekerProfile user = new JobSeekerProfile();
        user.setName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setLocation(userDto.getLocation());
        user.setOpenToRoles(new ArrayList<>());
//        int i=1;
//        for(String role :userDto.getRoles()){
//            Role createRole = new Role();
//            if(!role.trim().isEmpty()) {
//                createRole.setName(role.trim());
//                user.getOpenToRoles().add(createRole);
//                if(i==1){
//                    user.setPrimaryRole(createRole);
//                    i++;
//                }
//            }
//        }
        if(userDto.experience == null){
            user.setYearsOfExperience(0);
            user.setCurrentlyEmployed(false);
        }else{
            if(userDto.experience.equals("junior")){
                user.setYearsOfExperience(1);
            }else{
                user.setYearsOfExperience(3);
            }
            user.setCurrentlyEmployed(true);
        }
        SocialLink socialLink = new SocialLink();
        socialLink.setPlatform("resume");
        socialLink.setUrl(userDto.getResumeUrl());
        List<SocialLink> arr = new ArrayList<>();
        user.setSocialLinks(arr);

        return user;
    }
}
