package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveApprovalRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;

import java.util.List;

public interface LeaveApprovalService
{
    void approveLeave(LeaveApprovalRequestDto leaveApprovalRequestDto, Long approverId);

    List<LeaveRequestResponseDto> getPendingApprovals(Long approverId);
}
