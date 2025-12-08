package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.mapper.EmployeeMapper;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private final EmployeeRepository employeeRepository;

    @Autowired
    private final EmployeeMapper employeeMapper;


    @Override
    public EmployeeResponseDto getUserById(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Emplopyee not found "));

        return employeeMapper.toDto(employee);
    }
}
