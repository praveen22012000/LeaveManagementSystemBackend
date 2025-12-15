package com.lms.LMS.services;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Department;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.DepartmentMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
    private final DepartmentRepository departmentRepository;
    private final CompanyRepository companyRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto updateDepartment(Long departmentId, DepartmentRequestDto departmentRequestDto) {
        if (departmentRequestDto.getName() == null || departmentRequestDto.getName().isBlank()) {
            throw new IllegalArgumentException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }

        if (departmentRequestDto.getCompany_id() == null) {
            throw new IllegalArgumentException(ValidationMessage.COMPANY_ID_REQUIRED);
        }

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        Company company = companyRepository.findById(departmentRequestDto.getCompany_id())
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        boolean alreadyExists = departmentRepository.existsByNameAndCompany_IdAndIdNot(
                        departmentRequestDto.getName(),
                        departmentRequestDto.getCompany_id(),
                        departmentId
                );

        if (alreadyExists) {
            throw new AlreadyExistsException(ValidationMessage.DEPARTMENT_EXISTS);
        }

        department.setName(departmentRequestDto.getName());
        department.setCompany(company);
        Department updatedDepartment = departmentRepository.save(department);
        return departmentMapper.toDto(updatedDepartment);
    }
}
