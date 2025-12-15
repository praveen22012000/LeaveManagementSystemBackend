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
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final CompanyRepository companyRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto) {

        // 1. Get Company
        Company company = companyRepository.findById(departmentRequestDto.getCompany_id())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));

        // 2. Check if department already exists
        boolean exists = departmentRepository.existsByNameIgnoreCaseAndCompany_Id(
                departmentRequestDto.getName(),
                departmentRequestDto.getCompany_id()
        );

        if (exists) {
            throw new AlreadyExistsException(
                    "Department with name '" + departmentRequestDto.getName() + "' already exists"
            );
        }

        // 3. Map DTO → Entity
        Department department = departmentMapper.toEntity(departmentRequestDto);

        // 4. Set company
        department.setCompany(company);

        // 5. Save
        Department savedDepartment = departmentRepository.save(department);

        // 6. Map Entity → Response DTO
        return departmentMapper.toDto(savedDepartment);
    }

}
