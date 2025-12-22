package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;

public interface LeaveTypeService {
    LeaveTypeResponseDto updateLeaveType(Long id, LeaveTypeRequestDto requestDto);
    LeaveTypeResponseDto getLeaveTypeByid(Long id);
    LeaveTypeResponseDto addLeaveType(LeaveTypeRequestDto requestDto);
    void deleteLeaveType(Long id);
}
