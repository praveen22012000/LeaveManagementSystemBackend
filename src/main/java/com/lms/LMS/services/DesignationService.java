package com.lms.LMS.services;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface DesignationService {
    DesignationResponseDto updateDesignation(Long id, DesignationRequestDto designationRequestDto);

    DesignationResponseDto addDesignation(DesignationRequestDto dto);

    Page<DesignationResponseDto> getAllDesignations(Pageable pageable);
    DesignationResponseDto designationGetById(Long id);
    void deleteDesignation(Long id);
}
