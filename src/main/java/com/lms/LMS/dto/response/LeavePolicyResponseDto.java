package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeavePolicyResponseDto {
    //
    private Long id;
    private LeaveTypeResponseDto leaveType;
    private Integer minExperience;
    private Integer maxExperience;
    private Integer daysAllowed;
    private Boolean carryForwardAllowed;
    private Integer maxCarryForwardDays;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}