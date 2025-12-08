package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerifyOtpRequestDto {

    @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
    @Email(message = ValidationMessage.INVALID_EMAIL)
    private String email;

    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    @Size(min = 6, max = 6, message = ValidationMessage.INVALID_OTP)
    private String otp;
}
