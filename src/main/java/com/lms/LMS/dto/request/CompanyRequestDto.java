package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CompanyRequestDto {

    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    private String name;

    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    @Email(message = ValidationMessage.INVALID_EMAIL)
    private String email;

    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    private String address;

    @NotNull(message = ValidationMessage.MISSING_PARAMETER)
    @Min(value = 100000000, message = ValidationMessage.INVALID_INPUT)
    private Integer phoneNumber;

}
