package com.lms.LMS.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDto {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private LocalDate joinDate;
    private Integer previousExperience;
    private Long companyId;
    private Long departmentId;
    private Long designationId;
    private List<Long> roleIds;
}
