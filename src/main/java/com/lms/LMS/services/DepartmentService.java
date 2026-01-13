package com.lms.LMS.services;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto);
    void deleteDepartment(Long id);
    DepartmentResponseDto updateDepartment(Long departmentId, DepartmentRequestDto requestDto);
    public Page<DepartmentResponseDto> getDepartmentsByCompanyId(Long companyId, int page, int size);
    DepartmentResponseDto departmentGetById(Long id);

    public List<DepartmentResponseDto> getAllDepartment();
}
