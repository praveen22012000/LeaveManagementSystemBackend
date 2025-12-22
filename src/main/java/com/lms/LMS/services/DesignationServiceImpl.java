package com.lms.LMS.services;

import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.entities.Designation;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.DesignationMapper;
import com.lms.LMS.repositories.DesignationRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DesignationServiceImpl implements DesignationService{

    private final DesignationRepository designationRepository;
    private final DesignationMapper designationMapper;

    @Override
    public DesignationResponseDto designationGetById(Long id) {
        Designation designation = designationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.DESIGNATION_NOT_FOUND));

        return designationMapper.toDto(designation);
    }
}
