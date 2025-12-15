package com.lms.LMS.services;

import com.lms.LMS.dto.response.DepartmentResponseDto;

public interface DepartmentService {
    DepartmentResponseDto departmentGetById(Long id);
}
