package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmployeeRequestDto;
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
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;

import java.util.List;
import java.util.NoSuchElementException;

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
                                           EmployeeRequestDto employeeRequestDto) {

        if (employeeRequestDto.getFirstName() == null || employeeRequestDto.getFirstName().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }
        if (!employeeRequestDto.getFirstName().matches("[a-zA-Z]+")) {
            throw new InvalidFieldException(ValidationMessage.FIRST_NAME_INVALID);
        }

        if (employeeRequestDto.getLastName() == null || employeeRequestDto.getLastName().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }
        if (!employeeRequestDto.getLastName().matches("[a-zA-Z]+")) {
            throw new InvalidFieldException(ValidationMessage.LAST_NAME_INVALID);
        }

        if (employeeRequestDto.getEmail() == null || employeeRequestDto.getEmail().isEmpty()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }
        if (!employeeRequestDto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidFieldException(ValidationMessage.INVALID_EMAIL);
        }
        if (employeeRepository.existsByEmail(employeeRequestDto.getEmail())) {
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

        String password = employeeRequestDto.getPassword();
        if (password == null || password.length() < 8) {
            throw new InvalidFieldException(ValidationMessage.PASSWORD_TOO_SHORT);
        }

        Employee employee = employeeMapper.toEntity(employeeRequestDto);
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
}
