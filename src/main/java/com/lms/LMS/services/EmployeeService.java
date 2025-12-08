package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    Page<EmployeeResponseDto> getEmployeesByRole(Long companyId,Long roleId, Pageable pageable);
}
