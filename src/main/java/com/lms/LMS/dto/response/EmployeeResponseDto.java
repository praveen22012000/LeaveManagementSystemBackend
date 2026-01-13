package com.lms.LMS.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.*;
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

  @NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY)
  @Pattern(
          regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|yahoo\\.com|outlook\\.com|hotmail\\.com)$",
          message = ValidationMessage.INVALID_EMAIL
  )

  private String email;

  private LocalDate joinDate;

  @NotNull(message = ValidationMessage.EXPERIENCE_REQUIRED)
  @Min(value = 0, message = ValidationMessage.EXPERIENCE_INVALID)
  @Max(value = 50, message = ValidationMessage.EXPERIENCE_TOO_HIGH)
  private Integer previousExperience;

  private Long companyId;
  private Long departmentId;
  private Long designationId;
  private List<Long> roleIds;
}
