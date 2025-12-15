package com.lms.LMS.services;

import com.lms.LMS.dto.response.DepartmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface DepartmentService {
    public Page<DepartmentResponseDto> getDepartmentsByCompanyId(Long companyId, int page, int size);
    DepartmentResponseDto departmentGetById(Long id);
}
