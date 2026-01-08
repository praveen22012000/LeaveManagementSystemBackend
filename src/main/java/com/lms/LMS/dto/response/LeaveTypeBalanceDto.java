package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveTypeBalanceDto {
    private Long leaveTypeId;
    private String leaveTypeName;
    private Integer allocatedDays;
    private Integer carriedForwardDays;
    private Integer usedDays;
    private Integer remainingDays;
}