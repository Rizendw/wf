package com.mountblue.wellfoundclone.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialLinkDto {

    private Long id;
    private Long profileId;//profile id to which this social link belongs

    @NotBlank(message = "Platform is required")
    private String platform;

    @NotBlank(message = "URL is required")
    //@Pattern(regexp = "https?://.*", message = "URL must start with http/https")
    private String url;
}
