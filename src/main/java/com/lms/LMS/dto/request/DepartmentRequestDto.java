package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentRequestDto {
        @NotBlank(message = "Name cannot be empty")
        private String name;

        @NotNull(message = "Company Id is required")
        private Long company_id;
    }