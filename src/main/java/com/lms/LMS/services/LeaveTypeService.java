package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;

public interface LeaveTypeService {

    LeaveTypeResponseDto addLeaveType(LeaveTypeRequestDto requestDto);
}
