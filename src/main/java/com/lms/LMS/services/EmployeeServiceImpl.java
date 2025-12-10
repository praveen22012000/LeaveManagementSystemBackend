package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Role;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import org.springframework.data.domain.PageImpl;
import com.lms.LMS.repositories.EmployeeRepository;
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
import java.util.Collections;

import java.util.List;
import java.util.NoSuchElementException;

import java.util.ArrayList;


import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final CompanyRepository companyRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public EmployeeResponseDto addEmployee(Long companyId, Long departmentId, Long designationId, Long roleId,
                                           EmployeeResponseDto employeeResponseDto) {

        if (employeeResponseDto.getFirstName() == null || employeeResponseDto.getFirstName().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }
        if (!employeeResponseDto.getFirstName().matches("[a-zA-Z]+")) {
            throw new InvalidFieldException(ValidationMessage.FIRST_NAME_INVALID);
        }

        if (employeeResponseDto.getLastName() == null || employeeResponseDto.getLastName().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }
        if (!employeeResponseDto.getLastName().matches("[a-zA-Z]+")) {
            throw new InvalidFieldException(ValidationMessage.LAST_NAME_INVALID);
        }

        if (employeeResponseDto.getEmail() == null || employeeResponseDto.getEmail().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }
        if (!employeeResponseDto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidFieldException(ValidationMessage.INVALID_EMAIL);
        }
        if (employeeRepository.existsByEmail(employeeResponseDto.getEmail())) {
            throw new AlreadyExistsException(ValidationMessage.EMAIL_ALREADY_EXISTS);
        }
        if (companyId == null) throw new MissingParameterException(ValidationMessage.COMPANY_ID_REQUIRED);
        if (departmentId == null) throw new MissingParameterException(ValidationMessage.DEPARTMENT_ID_REQUIRED);
        if (designationId == null) throw new MissingParameterException(ValidationMessage.DESIGNATION_ID_REQUIRED);
        if (roleId == null) throw new MissingParameterException(ValidationMessage.ROLE_ID_REQUIRED);

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        Designation designation = designationRepository.findById(designationId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));

        String password = employeeResponseDto.getPassword();
        if (password == null || password.length() < 8) {
            throw new InvalidFieldException(ValidationMessage.PASSWORD_TOO_SHORT);
        }

        Employee employee = employeeMapper.toEntity(employeeResponseDto);
        employee.setCompany(company);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setRole(Collections.singletonList(role));
        employee.setPassword(passwordEncoder.encode(password));

        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(savedEmployee);
    }

    @Override
    public boolean companyExists(Long companyId) {
        return companyRepository.existsById(companyId);
    }

    // Paginated
    @Override
    public Page<EmployeeResponseDto> getAllEmployees(Long companyId, Pageable pageable) {
        Page<Employee> employees = employeeRepository.findByCompanyId(companyId, pageable);
        return employees.map(employeeMapper::toResponseDto);
    }

    // Non-paginated
    @Override
    public List<EmployeeResponseDto> getAllEmployeesByCompany(Long companyId) {
        List<Employee> employees = employeeRepository.findAllByCompanyId(companyId);
        return employeeMapper.toResponseDtoList(employees);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.EMPLOYEE_ID_NOT_FOUND));
        employeeRepository.delete(employee);
    }

    @Override
    public Page<EmployeeResponseDto> getEmployeesByRole(Long companyId, Long roleId, Pageable pageable) {

        int page = pageable.getPageNumber();
        int size = pageable.getPageSize();

        if (page < 0 || size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));

        List<Employee> allEmployees = new ArrayList<>(role.getEmployee());

        if (allEmployees.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_ID_EXIST_NOT_EMPLOYEE);
        }
        if (allEmployees.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.ROLE_HAS_NO_EMPLOYEE);
        }

        int start = page * size;
        int end = Math.min(start + size, allEmployees.size());

        if (start >= allEmployees.size()) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_ID_EXIST_NOT_EMPLOYEE_FOR_PAGE);
        }

        List<Employee> paginatedEmployees = allEmployees.subList(start, end);

        List<EmployeeResponseDto> employeeDto = paginatedEmployees.stream()
                .map(employeeMapper::toResponseDto)
                .toList();

        return new PageImpl<>(employeeDto, pageable, allEmployees.size());
    }

    @Override
    public EmployeeResponseDto getUserById(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Emplopyee not found "));

        return employeeMapper.toResponseDto(employee);
    }
}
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