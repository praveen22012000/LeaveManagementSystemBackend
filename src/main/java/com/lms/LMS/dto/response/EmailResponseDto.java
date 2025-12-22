package com.lms.LMS.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmailResponseDto {
    private Long id;
    private String displayName;
    private String sentEmail;
    private String hostName;
    private Long port;
    private String protocol;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String ccMailAddress;
}
