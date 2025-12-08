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
public class NewPasswordRequestDto {
    @NotBlank(message = ValidationMessage.MISMATCH_INPUT)
    @Size(min = 8, max = 20, message = ValidationMessage.MIN_REQUIREMENT)
    private String newPassword;

    @NotBlank(message = ValidationMessage.MIN_REQUIREMENT)
    private String confirmPassword;

    @Email
    @NotBlank
    private String email;

}
