package com.lms.LMS.services;

import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.entities.Department;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.DepartmentMapper;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto departmentGetById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        return departmentMapper.toDto(department);
    }
}
