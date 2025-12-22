package com.lms.LMS.services;

import com.lms.LMS.dto.response.DesignationResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface DesignationService {
    DesignationResponseDto designationGetById(Long id);
    void deleteDesignation(Long id);
}
