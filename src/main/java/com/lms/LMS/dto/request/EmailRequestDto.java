package com.lms.LMS.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmailRequestDto {
    @NotBlank(message = ValidationMessage.DISPLAY_NAME_REQUIRED)
//    @Pattern(regexp = "^[A-Za-z]+(\\s[A-Za-z]+)*$", message = ValidationMessage.INVALID_NAME_VALID)
    private String displayName;

    @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
    @Email(message = ValidationMessage.INVALID_EMAIL)
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$",
            message = ValidationMessage.INVALID_EMAIL
    )
    private String sentEmail;

    @NotBlank(message = ValidationMessage.HOST_NAME_REQUIRED)
    private String hostName;

    @NotNull(message = ValidationMessage.PORT_REQUIRED)
    @Min(value = 1, message = ValidationMessage.INVALID_PORT)
    @Max(value = 65535, message = ValidationMessage.INVALID_PORT)
    private Long port;

    @NotBlank(message = ValidationMessage.PROTOCOL_REQUIRED)
    private String protocol;

    @NotBlank(message = ValidationMessage.PASSWORD_NOT_EMPTY)
    @Size(min = 6, message = ValidationMessage.PASSWORD_MIN_LENGTH)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Email(message = ValidationMessage.INVALID_EMAIL)
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$",
            message = ValidationMessage.INVALID_EMAIL
    )
    private String ccMailAddress;
}
