package com.lms.LMS.services;

import org.springframework.web.HttpRequestMethodNotSupportedException;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Employee;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface EmployeeService {
     void updatePassword(String email, String newPassword, String confirmPassword) throws HttpRequestMethodNotSupportedException;

    EmployeeResponseDto addEmployee(Long companyId,Long departmentId,Long designationId,Long roleId, @Valid EmployeeResponseDto employeeResponseDto);
    boolean companyExists(Long companyId);

    // Paginated
    Page<EmployeeResponseDto> getAllEmployees(Long companyId, Pageable pageable);

    // Non-paginated
    List<EmployeeResponseDto> getAllEmployeesByCompany(Long companyId);

    void deleteEmployee(Long id);
    Page<EmployeeResponseDto> getEmployeesByRole(Long companyId,Long roleId, Pageable pageable);

    EmployeeResponseDto getUserById(Long id);
    EmployeeResponseDto updateEmployee(Long id, EmployeeResponseDto employeeResponseDto);

}
