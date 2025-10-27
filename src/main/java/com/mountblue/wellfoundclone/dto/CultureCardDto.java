package com.mountblue.wellfoundclone.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CultureCardDto {

    private Long id;
    private String workStyle;
    private List<String> motivations;
    private List<String> values;
    private List<String> techInterests;
    private String idealWorkplaceDescription;
    private Long profileId;
}
