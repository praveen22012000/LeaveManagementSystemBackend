package com.lms.LMS.services;

import com.lms.LMS.dto.response.EmailResponseDto;

import java.util.List;

public interface EmailService {
    List<EmailResponseDto> getAllEmails();
}
