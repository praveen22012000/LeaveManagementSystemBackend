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

    @NotBlank(message = "OTP is Required")
    @Size(min = 6, max = 6, message = "OTP must be 6 digits")
    private String otp;
}
