package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendOtpRequest {

    @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
    @Email(message = ValidationMessage.INVALID_EMAIL)
    private String email;
}
