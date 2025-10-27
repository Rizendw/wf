package com.mountblue.wellfoundclone.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
public class CreateCompanyRequestDto {
    private String companyName;
    private String city;
    private String state;
    private String country;
    private String workEmail;
    private String userName;
    private String website;
    private String location;
    private String role;
    private String pitch;
    private Long phone;
    private String numEmployees;
    private String terms;
    private String logoUrl;
    private String profileUrl;

}
