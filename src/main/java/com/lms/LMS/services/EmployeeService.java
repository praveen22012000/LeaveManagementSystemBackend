package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;

public interface EmployeeService {
    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
}
