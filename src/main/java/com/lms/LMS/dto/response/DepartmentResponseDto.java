package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepartmentResponseDto {
    private Long id;
    private String name;
    private Long company_id;
}
