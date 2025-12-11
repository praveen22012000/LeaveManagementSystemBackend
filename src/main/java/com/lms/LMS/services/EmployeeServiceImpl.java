package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.transaction.Transactional;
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
import com.lms.LMS.entities.*;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.repositories.*;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.CustomBadRequestException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Collections;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder passwordEncoder;


    @Override
    public void updatePassword(String email,String newPassword,String confirmPassword){
        if(!newPassword.equals(confirmPassword)){
            throw new CustomBadRequestException("Passwords do not match");
        }
        if(newPassword.length()<6){
            throw new CustomBadRequestException("Password length less than 6");
        }
        Employee employee = employeeRepository.findByEmail (email)
                .orElseThrow(()->new ResourceNotFoundException("No Account found for email : "+ email));

        if (passwordEncoder.matches(newPassword, employee.getPassword())) {
            throw new AlreadyExistsException("This password is already used for this account");
        }
        employee.setPassword(passwordEncoder.encode(newPassword));
        employeeRepository.save(employee);
    }
@RequiredArgsConstructor
@Transactional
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

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeResponseDto dto) {

        if (id == null) throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER);
        if (dto == null) throw new MissingParameterException(ValidationMessage.FIELD_MISSING);

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.EMPLOYEE_ID_NOT_FOUND));


        if (dto.getFirstName() == null || dto.getFirstName().isBlank())
            throw new MissingFieldException(ValidationMessage.NAME_CANNOT_BE_EMPTY);

        if (!dto.getFirstName().matches("[a-zA-Z]+"))
            throw new InvalidFieldException(ValidationMessage.FIRST_NAME_INVALID);

        if (dto.getLastName() == null || dto.getLastName().isBlank())
            throw new MissingFieldException(ValidationMessage.LAST_NAME_INVALID);

        if (!dto.getLastName().matches("[a-zA-Z]+"))
            throw new InvalidFieldException(ValidationMessage.LAST_NAME_INVALID);

        if (dto.getEmail() == null || dto.getEmail().isBlank())
            throw new MissingFieldException(ValidationMessage.EMAIL_NOT_EMPTY);

        if (!dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$"))
            throw new InvalidParameterException(ValidationMessage.INVALID_EMAIL);

        if (employeeRepository.existsByEmail(dto.getEmail())
                && !existing.getEmail().equals(dto.getEmail()))
            throw new AlreadyExistsException(ValidationMessage.EMAIL_ALREADY_EXISTS);

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setJoinDate(dto.getJoinDate());
        existing.setPreviousExperience(dto.getPreviousExperience());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        if (dto.getCompanyId() != null) {
            Company comp = companyRepository.findById(dto.getCompanyId())
                    .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));
            existing.setCompany(comp);
        }

        if (dto.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));
            existing.setDepartment(dept);
        }

        if (dto.getDesignationId() != null) {
            Designation desig = designationRepository.findById(dto.getDesignationId())
                    .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND));
            existing.setDesignation(desig);
        }

        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            List<Role> roles = dto.getRoleIds().stream()
                    .map(r -> roleRepository.findById(r)
                            .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND)))
                    .collect(Collectors.toList());

            existing.getRole().clear();
            existing.getRole().addAll(roles);
        }

        Employee updated = employeeRepository.save(existing);
        return employeeMapper.toResponseDto(updated);
    }




}
