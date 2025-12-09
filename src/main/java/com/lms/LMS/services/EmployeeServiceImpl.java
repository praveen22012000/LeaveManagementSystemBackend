package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.InvalidFieldException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final CompanyRepository companyRepository;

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
        if (id == null || id <= 0) {
            throw new InvalidParameterException("Invalid employee id");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new InvalidFieldException("Employee Id Not Found"));
        employeeRepository.delete(employee);
    }
}
