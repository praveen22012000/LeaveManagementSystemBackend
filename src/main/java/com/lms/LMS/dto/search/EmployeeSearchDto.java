package com.lms.LMS.dto.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSearchDto {
    private Long companyId;
    private Long departmentId;
    private Long roleId;
    private String name;
    private String email;
}

