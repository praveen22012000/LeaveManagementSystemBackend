package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDto {
    //private Long id;
  private Long EmployeeId;
  private String firstName;
  private String lastName;
  private String email;
  private LocalDate joinDate;
  private Integer previousExperience;
  private Long companyId;
  private Long departmentId;
  private Long designationId;
  private List<Long> roleIds;
}
