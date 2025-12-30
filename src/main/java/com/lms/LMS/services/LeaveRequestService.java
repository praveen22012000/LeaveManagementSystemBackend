package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LeaveRequestService {
public interface LeaveRequestService {
    LeaveRequestResponseDto createLeaveRequest(LeaveRequestDto dto, String userEmail);

    // Paginated
    Page<LeaveRequestResponseDto> getAllLeaveRequests(Pageable pageable);

    // Non-paginated
    List<LeaveRequestResponseDto> getAllLeaveRequests();
    public void deleteLeaveRequest(Long leaveRequestId, String userEmail);

    LeaveRequestResponseDto getLeaveRequestById(Long id);

    java.util.List<String> getCcEmails(String userEmail);
}
