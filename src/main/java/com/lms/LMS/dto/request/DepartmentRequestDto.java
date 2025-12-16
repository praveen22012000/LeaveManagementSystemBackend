package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DepartmentRequestDto {
    @NotBlank(message = ValidationMessage.DEPARTMENT_NAME)
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = ValidationMessage.NAME
    )
    private String name;

    @NotNull(message = "Company Id is required")
    @NotNull(message = ValidationMessage.COMPANY_ID_MISSING)
    @Positive(message = ValidationMessage.CAMPANY_NEGATIVE)
    private Long company_id;
}
