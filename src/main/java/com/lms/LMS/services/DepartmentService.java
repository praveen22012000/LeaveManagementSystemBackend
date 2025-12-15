package com.lms.LMS.services;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;

public interface DepartmentService {
    DepartmentResponseDto updateDepartment(Long departmentId, DepartmentRequestDto requestDto);
}
