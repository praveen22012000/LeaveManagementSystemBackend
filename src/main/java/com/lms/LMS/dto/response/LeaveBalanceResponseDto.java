package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveBalanceResponseDto {
    private Long employeeId;
    private String employeeName;
    private Integer year;
    private List<LeaveTypeBalanceDto> leaveBalances;
}
