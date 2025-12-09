package com.lms.LMS.services;

import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.InvalidFieldException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepository;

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
