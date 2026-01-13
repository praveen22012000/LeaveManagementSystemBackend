package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CompanyRequestDto {

    @NotBlank(message = ValidationMessage.MISMATCH_FIELD)
    private String name;

    @NotBlank(message = ValidationMessage.MISMATCH_FIELD)
    @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|yahoo\\.com|outlook\\.com|hotmail\\.com)$",
            message = ValidationMessage.INVALID_EMAIL
    )
    private String email;

    @NotBlank(message = ValidationMessage.MISMATCH_FIELD)
    private String address;

    @NotNull(message = ValidationMessage.MISMATCH_FIELD)
    @Min(value = 100000000, message = ValidationMessage.INVALID_INPUT)
    private Long phoneNumber;

}
