package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDto addEmployee(Long companyId,Long departmentId,Long designationId,Long roleId, @Valid EmployeeRequestDto employeeRequestDto);
    boolean companyExists(Long companyId);

    // Paginated
    Page<EmployeeResponseDto> getAllEmployees(Long companyId, Pageable pageable);

    // Non-paginated
    List<EmployeeResponseDto> getAllEmployeesByCompany(Long companyId);

    void deleteEmployee(Long id);
}
