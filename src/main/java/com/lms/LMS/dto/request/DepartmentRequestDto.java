package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class DepartmentRequestDto {
    private String name;

    @NotNull(message = "Company Id is required")
    private Long company_id;
}
