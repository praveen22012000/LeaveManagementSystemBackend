package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

public interface EmployeeService {
    EmployeeResponseDto addEmployee(Long companyId,Long departmentId,Long designationId,Long roleId, @Valid EmployeeRequestDto employeeRequestDto);
}
