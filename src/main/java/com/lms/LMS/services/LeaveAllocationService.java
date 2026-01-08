package com.lms.LMS.services;

import com.lms.LMS.dto.request.CarryForwardRequestDto;
import com.lms.LMS.dto.response.LeaveBalanceResponseDto;

public interface LeaveAllocationService {
    void allocateLeavesForYear(Integer year);

    void processCarryForward(CarryForwardRequestDto carryForwardRequestDto);

    LeaveBalanceResponseDto getEmployeeLeaveBalance(Long employeeId, Integer year);

    java.util.List<LeaveBalanceResponseDto> getAllAllocations(Integer year);
}
