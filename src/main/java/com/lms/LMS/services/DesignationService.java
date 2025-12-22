package com.lms.LMS.services;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface DesignationService {
    DesignationResponseDto addDesignation(DesignationRequestDto dto);

    DesignationResponseDto designationGetById(Long id);
    void deleteDesignation(Long id);
}
