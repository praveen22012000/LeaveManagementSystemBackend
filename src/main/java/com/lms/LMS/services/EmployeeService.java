package com.lms.LMS.services;


import com.lms.LMS.dto.response.EmployeeResponseDto;

public interface EmployeeService {

    EmployeeResponseDto getUserById(Long id);
}
