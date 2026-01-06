package com.lms.LMS.services;

import com.lms.LMS.dto.request.EmailRequestDto;
import com.lms.LMS.dto.response.EmailResponseDto;

import java.util.List;

public interface EmailService {
    EmailResponseDto createEmail(EmailRequestDto emailRequestDto);
    EmailResponseDto updateEmail(Long id, EmailRequestDto emailRequestDto);
    List<EmailResponseDto> getAllEmails();
    EmailResponseDto getEmailById(Long id);
    void sendEmployeePassword(String toEmail, String password);

}
