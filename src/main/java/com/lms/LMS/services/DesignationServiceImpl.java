package com.lms.LMS.services;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Designation;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.lms.LMS.mapper.DesignationMapper;
import com.lms.LMS.repositories.DesignationRepository;

@Service
@RequiredArgsConstructor
public class DesignationServiceImpl implements DesignationService {

    private final DesignationRepository designationRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationMapper designationMapper;

    @Override
    public DesignationResponseDto updateDesignation(Long id, DesignationRequestDto designationRequestDto) {

        if (designationRequestDto.getName() == null || designationRequestDto.getName().isBlank()) {
            throw new IllegalArgumentException(ValidationMessage.NAME_CANNOT_BE_EMPTY);
        }

        if (designationRequestDto.getDepartmentId() == null) {
            throw new IllegalArgumentException(ValidationMessage.DESIGNATION_ID_REQUIRED);
        }


        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND));


        Department department = departmentRepository.findById(designationRequestDto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        boolean alreadyExists = designationRepository.existsByNameAndDepartmentIdAndIdNot(
                designationRequestDto.getName(),
                designationRequestDto.getDepartmentId(),
                id
        );

        if (alreadyExists) {
            throw new AlreadyExistsException(ValidationMessage.ALREADY_EXIST);
        }


        designation.setName(designationRequestDto.getName());
        designation.setDepartment(department);


        Designation updatedDesignation = designationRepository.save(designation);


        return designationMapper.toDto(updatedDesignation);
    }
}
