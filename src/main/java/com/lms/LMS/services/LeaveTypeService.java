package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;

public interface LeaveTypeService {
    LeaveTypeResponseDto getLeaveTypeByid(Long id);

}
