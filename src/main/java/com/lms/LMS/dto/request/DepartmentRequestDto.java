package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DepartmentRequestDto {
    private String name;

    @NotNull(message = "Company Id is required")
    private Long company_id;
}
