package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import lombok.AllArgsConstructor;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DesignationRequestDto {

    @NotBlank(message = ValidationMessage.DESIGNATION_NAME_EMPTY)
    private String name;

    @NotNull(message = ValidationMessage.DEPARTMENT_ID_REQUIRED)
    private Long departmentId;
}
