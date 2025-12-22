package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import org.springframework.data.domain.Page;

public interface LeaveTypeService {
    Page<LeaveTypeResponseDto> getAllLeaveTypes(int page, int size);

    LeaveTypeResponseDto updateLeaveType(Long id, LeaveTypeRequestDto requestDto);
    LeaveTypeResponseDto getLeaveTypeByid(Long id);
    LeaveTypeResponseDto addLeaveType(LeaveTypeRequestDto requestDto);
    void deleteLeaveType(Long id);
}
