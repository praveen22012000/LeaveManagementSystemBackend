package com.lms.LMS.services;

import com.lms.LMS.config.EmailConfig;
import com.lms.LMS.dto.request.EmailRequestDto;
import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.entities.Email;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.EmailMapper;
import com.lms.LMS.repositories.EmailRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Properties;

@Service
public class EmailServiceImpl implements EmailService{

    @Autowired
    private EmailRepository emailRepository;

    @Autowired
    private EmailMapper emailMapper;

    // -------------------- Add Email --------------------
    @Override
    @Transactional
    public EmailResponseDto createEmail(@Valid EmailRequestDto dto) {
        // Allow only one email configuration
        if (emailRepository.count() > 0) {
            throw new AlreadyExistsException(
                    ValidationMessage.EMAIL_CONFIGURATION_ALREADY_EXIST
            );
        }
        // Check duplicate sender email
        if (emailRepository.existsBySentEmail(dto.getSentEmail())) {
            throw new AlreadyExistsException(
                    ValidationMessage.EMAIL_ALREADY_EXISTS
            );
        }
        // Map DTO → Entity
        Email email = emailMapper.toEntity(dto);
        // Save password as plain text
        email.setPassword(dto.getPassword());
        // Save entity
        Email savedEmail = emailRepository.save(email);
        // Map Entity → Response DTO
        return emailMapper.toResponseDto(savedEmail);
    }

    @Override
    @Transactional
    public EmailResponseDto updateEmail(Long id, @Valid EmailRequestDto dto) {
        Email existingEmail = emailRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.EMAIL_CONFIGURE_NOT_FOUND + id)
                );

        // -------------------- Sent Email uniqueness check --------------------
        if (dto.getSentEmail() != null &&
                !dto.getSentEmail().equals(existingEmail.getSentEmail())) {

            if (emailRepository.existsBySentEmail(dto.getSentEmail())) {
                throw new AlreadyExistsException(
                        ValidationMessage.EMAIL_ALREADY_EXISTS
                );
            }
        }

        // -------------------- Hostname uniqueness check --------------------
        if (dto.getHostName() != null &&
                !dto.getHostName().equals(existingEmail.getHostName())) {

            emailRepository.findByHostName(dto.getHostName())
                    .filter(email -> !email.getId().equals(existingEmail.getId()))
                    .ifPresent(e -> {
                        throw new AlreadyExistsException(
                                ValidationMessage.HOSTNAME_ALREADY_EXISTS
                        );
                    });
        }

        // -------------------- Update fields using MapStruct --------------------
        emailMapper.updateEntityFromDto(dto, existingEmail);

        // -------------------- Password update rule --------------------
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existingEmail.setPassword(dto.getPassword());
        }

        Email updatedEmail = emailRepository.save(existingEmail);
        return emailMapper.toResponseDto(updatedEmail);
    }

    @Override
    public List<EmailResponseDto> getAllEmails() {
        List<Email> emailList = emailRepository.findAll();
        return emailMapper.toResponseDtoList(emailList);
    }

    @Override
    public EmailResponseDto getEmailById(Long id) {
        Email email = emailRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.EMAIL_CONFIGURE_NOT_FOUND + id
                        )
                );
        return emailMapper.toResponseDto(email);
    }

    @Override
    public void sendEmployeePassword(String recipientEmail, String password) {
        // Get email configuration from DB
        Email emailConfig = emailRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException(ValidationMessage.EMAIL_CONFIG_NOT_FOUND));

        // Create JavaMailSender dynamically
        JavaMailSender mailSender = EmailConfig.createMailSender(emailConfig);

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(recipientEmail);
            message.setSubject("Your LMS Account Credentials");
            message.setText("Welcome to LMS!\n\n" +
                    "Your password: " + password +
                    "\nPlease log in and change it after first login.");

            try {
            mailSender.send(message);
            } catch (Exception ex) {
                ex.printStackTrace();
                throw new RuntimeException(ValidationMessage.INVALID_UNREACHABLE_EMAIL);
        }
    }
}
