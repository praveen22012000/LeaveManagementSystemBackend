package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;

public interface LeaveRequestService
{
    LeaveRequestResponseDto createLeaveRequest(LeaveRequestDto dto, String userEmail);
    public void deleteLeaveRequest(Long leaveRequestId, String userEmail);

    LeaveRequestResponseDto getLeaveRequestById(Long id);
}