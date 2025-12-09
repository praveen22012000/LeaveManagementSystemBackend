package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CompanyRepository companyRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final RoleRepository roleRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {


        if (id == null) {
            throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER_MSG);
        }

        if (employeeRequestDto == null) {
            throw new MissingParameterException(ValidationMessage.FIELD_MISSING);
        }


        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_ID_EXIST_NOT_EMPLOYEE));


        if (employeeRepository.existsByEmail(employeeRequestDto.getEmail()) &&
                !existingEmployee.getEmail().equals(employeeRequestDto.getEmail())) {
            throw new AlreadyExistsException(ValidationMessage.EMAIL_ALREADY_EXISTS);
        }

        existingEmployee.setFirstName(employeeRequestDto.getFirstName());
        existingEmployee.setLastName(employeeRequestDto.getLastName());
        existingEmployee.setEmail(employeeRequestDto.getEmail());
        existingEmployee.setJoinDate(employeeRequestDto.getJoinDate());
        existingEmployee.setPreviousExperience(employeeRequestDto.getPreviousExperience());

        // Update password only if provided
        if (employeeRequestDto.getPassword() != null && !employeeRequestDto.getPassword().isBlank()) {
            existingEmployee.setPassword(employeeRequestDto.getPassword());
        }

        //  Update Relationships
        if (employeeRequestDto.getCompanyId() != null) {
            Company company = companyRepository.findById(employeeRequestDto.getCompanyId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND + employeeRequestDto.getCompanyId()));
            existingEmployee.setCompany(company);
        }

        if (employeeRequestDto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(employeeRequestDto.getDepartmentId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND + employeeRequestDto.getDepartmentId()));
            existingEmployee.setDepartment(department);
        }

        if (employeeRequestDto.getDesignationId() != null) {
            Designation designation = designationRepository.findById(employeeRequestDto.getDesignationId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND + employeeRequestDto.getDesignationId()));
            existingEmployee.setDesignation(designation);
        }

        if (employeeRequestDto.getRoleIds() != null && !employeeRequestDto.getRoleIds().isEmpty()) {
            List<Role> roles = employeeRequestDto.getRoleIds().stream()
                    .map(roleId -> roleRepository.findById(roleId)
                            .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND)))
                    .collect(Collectors.toList());
            existingEmployee.setRole(roles);
        }
        if (employeeRequestDto.getFirstName() == null || employeeRequestDto.getFirstName().isBlank()) {
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }

        if (employeeRequestDto.getLastName() == null || employeeRequestDto.getLastName().isBlank()) {
            throw new MissingFieldException(ValidationMessage.LAST_NAME_INVALID);
        }

        if (!employeeRequestDto.getLastName().matches("[a-zA-Z]+")) {
            throw new MissingFieldException(ValidationMessage.LAST_NAME_INVALID);
        }

        if (employeeRequestDto.getEmail() == null || employeeRequestDto.getEmail().isBlank()) {
            throw new MissingFieldException(ValidationMessage.EMAIL_NOT_EMPTY);
        }

        if (!employeeRequestDto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidParameterException(ValidationMessage.INVALID_EMAIL);
        }

        // Check if no changes detected (already updated)
        if (checkIfNoChanges(existingEmployee, employeeRequestDto)) {
            throw new AlreadyUpdatedException(ValidationMessage.ALREADY_UPDATED);
        }

        //  Save Updated Employee

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return employeeMapper.toResponseDto(updatedEmployee);
    }

    private boolean checkIfNoChanges(Employee existing, EmployeeRequestDto dto) {
        // Compare basic fields
        if (!existing.getFirstName().equals(dto.getFirstName())) return false;
        if (!existing.getLastName().equals(dto.getLastName())) return false;
        if (!existing.getEmail().equals(dto.getEmail())) return false;

        // Compare nullable fields
        if (!java.util.Objects.equals(existing.getJoinDate(), dto.getJoinDate())) return false;
        if (!java.util.Objects.equals(existing.getPreviousExperience(), dto.getPreviousExperience())) return false;

        if (dto.getCompanyId() != null) {
            if (existing.getCompany() == null || !existing.getCompany().getId().equals(dto.getCompanyId())) {
                return false;
            }
        }

        if (dto.getDepartmentId() != null) {
            if (existing.getDepartment() == null || !existing.getDepartment().getId().equals(dto.getDepartmentId())) {
                return false;
            }
        }

        if (dto.getDesignationId() != null) {
            if (existing.getDesignation() == null || !existing.getDesignation().getId().equals(dto.getDesignationId())) {
                return false;
            }
        }

        // Compare roles (as a set of IDs)
        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            if (existing.getRole() == null || existing.getRole().isEmpty()) {
                return false;
            }

            java.util.Set<Long> existingRoleIds = existing.getRole().stream()
                    .map(Role::getId)
                    .collect(java.util.stream.Collectors.toSet());

            java.util.Set<Long> incomingRoleIds = new java.util.HashSet<>(dto.getRoleIds());

            if (!existingRoleIds.equals(incomingRoleIds)) {
                return false;
            }
        }

        // All fields are identical
        return true;
    }
}
