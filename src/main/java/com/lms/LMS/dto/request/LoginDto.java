package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto
{
    @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
    @Email(message = ValidationMessage.INVALID_EMAIL)
    private String email;

    @NotBlank(message = ValidationMessage.PASSWORD_NOT_EMPTY)
    @Size(min = 6, message = ValidationMessage.PASSWORD_MIN_LENGTH)
    private String password;
}
