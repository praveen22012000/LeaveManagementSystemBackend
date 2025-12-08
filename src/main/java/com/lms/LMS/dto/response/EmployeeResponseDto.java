package com.lms.LMS.dto.response;

import lombok.Data;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String joinDate;
    private Integer previousExperience;

    private Long companyId;
    private Long departmentId;
    private Long designationId;
}
