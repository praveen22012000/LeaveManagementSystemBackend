package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmailRequestDto;
import com.lms.LMS.dto.response.EmailResponseDto;

public interface EmailService {
    EmailResponseDto createEmail(EmailRequestDto emailRequestDto);
    EmailResponseDto updateEmail(Long id, EmailRequestDto emailRequestDto);
}

