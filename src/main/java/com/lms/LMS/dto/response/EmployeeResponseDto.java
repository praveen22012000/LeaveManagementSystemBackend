package com.lms.LMS.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDto {
  private Long id;
  private String firstName;
  private String lastName;
  private String email;
  @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
  private String password;
  private LocalDate joinDate;
  private Integer previousExperience;
  private Long companyId;
  private Long departmentId;
  private Long designationId;
  private List<Long> roleIds;
}
