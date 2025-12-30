package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;

public interface LeaveRequestService {
    LeaveRequestResponseDto createLeaveRequest(LeaveRequestDto dto, String userEmail);

    java.util.List<String> getCcEmails(String userEmail);
}
