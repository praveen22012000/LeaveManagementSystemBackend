package com.lms.LMS.services;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Designation;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.DesignationMapper;
import com.lms.LMS.repositories.DepartmentRepository;
import com.lms.LMS.repositories.DesignationRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

        boolean alreadyExists = designationRepository.existsByNameAndDepartment_IdAndIdNot(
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
    @Override
    public DesignationResponseDto addDesignation(DesignationRequestDto dto) {
        // Check if department exists
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException(ValidationMessage.DEPARTMENT_NOT_FOUND));

        // Validate Designation Name: only letters allowed
        if (!dto.getName().matches("^[A-Za-z ]+$")) {
            throw new RuntimeException(ValidationMessage.DESIGNATION_ALPHABETIC);
        }

        // Check for duplicate in the same department
        if (designationRepository.existsByDepartmentIdAndName(dto.getDepartmentId(), dto.getName())) {
            throw new RuntimeException(ValidationMessage.DESIGNATION_ALREADT_EXIST);
        }

        // Map DTO → Entity
        Designation designation = designationMapper.toEntity(dto);
        designation.setDepartment(department);

        // Save
        Designation saved = designationRepository.save(designation);

        // Return response DTO
        return designationMapper.toDto(saved);
    }


    @Override
    public Page<DesignationResponseDto> getAllDesignations(Pageable pageable) {
        Page<Designation> designations = designationRepository.findAll(pageable);
        return designations.map(designationMapper::toDto);
    }

    @Override
    public DesignationResponseDto designationGetById(Long id) {
        Designation designation = designationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND));

        return designationMapper.toDto(designation);
    }

    @Override
    public void deleteDesignation(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.INVALID_ID
            );
        }

        Designation designation = designationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.DESIGNATION_NOT_FOUND
                        ));

        if (designation.getEmployee() != null && !designation.getEmployee().isEmpty()) {
            throw new InvalidParameterException(
                    ValidationMessage.FOREIGN_KEY_CONSTRAINT
            );
        }


        designationRepository.delete(designation);
    }
}
