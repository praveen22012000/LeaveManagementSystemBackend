package com.lms.LMS.services;

import com.lms.LMS.entities.Department;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor

public class DepartmentServiceImpl implements DepartmentService{
    @Autowired
    private final DepartmentRepository departmentRepository;
    @Override
    public void deleteDepartment(Long id){
        if (id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.DEPARTMENT_ID_INVALID
            );
        }

        Department department= departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND+ id));
        departmentRepository.delete(department);
    }
}
