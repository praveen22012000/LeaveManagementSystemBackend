package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Role;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
    private final EntityManager entityManager;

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
}

