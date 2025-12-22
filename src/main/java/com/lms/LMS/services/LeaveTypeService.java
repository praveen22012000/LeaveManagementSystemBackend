package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import org.springframework.data.domain.Page;

public interface LeaveTypeService {
    Page<LeaveTypeResponseDto> getAllLeaveTypes(int page, int size);

}
