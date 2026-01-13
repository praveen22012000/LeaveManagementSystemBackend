package com.lms.LMS.services;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Department;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.DepartmentMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.repositories.DesignationRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class DepartmentServiceImpl implements DepartmentService {
    private final EmployeeRepository employeeRepository;
    private final DesignationRepository designationRepository;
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

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto) {

        Company company = companyRepository.findById(departmentRequestDto.getCompany_id())
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        boolean exists = departmentRepository.existsByNameIgnoreCaseAndCompany_Id(
                departmentRequestDto.getName(),
                departmentRequestDto.getCompany_id()
        );

        if (exists) {
            throw new AlreadyExistsException(
                    "Department with name '" + departmentRequestDto.getName() + "' already exists"
            );
        }

        Department department = departmentMapper.toEntity(departmentRequestDto);
        department.setCompany(company);

        Department savedDepartment = departmentRepository.save(department);
        return departmentMapper.toDto(savedDepartment);
    }

    @Override
    public Page<DepartmentResponseDto> getDepartmentsByCompanyId(Long companyId, int page, int size) {

        if (companyId == null) {
            throw new MissingParameterException("companyId can not be null");
        }

        if (size <= 0) {
            throw new InvalidPageSizeException("Invalid value for the size");
        }

        if (page < 0) {
            throw new InvalidPageSizeException("Invalid value for the page");
        }

        if (!companyRepository.existsById(companyId)) {
            throw new ResourceNotFoundException("Company does not exist in ID " + companyId);
        }

        PageRequest pageable = PageRequest.of(page, size);
        Page<Department> departmentPage =
                departmentRepository.findByCompanyId(companyId, pageable);

        if (departmentPage.getTotalElements() == 0) {
            throw new ResourceNotFoundException("No departments exist for this company");
        }

        if (page >= departmentPage.getTotalPages()) {
            throw new ResourceNotFoundException("page is not found");
        }

        return departmentPage.map(departmentMapper::toDto);
    }

    @Override
    public DepartmentResponseDto departmentGetById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        return departmentMapper.toDto(department);
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {

        if (id == null || id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.DEPARTMENT_ID_INVALID
            );
        }

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.DEPARTMENT_NOT_FOUND
                        ));

        //  RULE 1: Employee check
        if (employeeRepository.existsByDepartment_Id(id)) {
            throw new IllegalStateException(
                    "Cannot delete department. Employees are still assigned to this department."
            );
        }

        //  RULE 2: Designation check
        if (designationRepository.existsByDepartmentIdAndName(id, department.getName())) {
            throw new IllegalStateException(
                    "Cannot delete department. Designations are still linked to this department."
            );
        }

        // Safe to delete
        departmentRepository.delete(department);
    }

    public List<DepartmentResponseDto> getAllDepartment()
    {
        List<Department> departments=departmentRepository.findAll();

        List<DepartmentResponseDto> responseDtos= departments.stream().map(departmentMapper:: toDto).toList();

        return responseDtos;
    }

}
