package com.lms.LMS.controller;

import com.lms.LMS.dto.request.EmailRequestDto;
import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmailService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.EMAIL)
public class EmailController {
    @Autowired
    private EmailService emailService;

    @PostMapping(EndpointBundle.ADD)
    public ResponseEntity<ResponseWrapper<EmailResponseDto>> createEmail(
            @Valid @RequestBody EmailRequestDto emailRequestDto) {
        EmailResponseDto createdEmail = emailService.createEmail(emailRequestDto);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.SUCCESSFUL,
                        createdEmail
                ));
    }

    // -------------------- Update Email Configuration --------------------
    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<EmailResponseDto>> updateEmail(
            @PathVariable Long id,
            @Valid @RequestBody EmailRequestDto emailRequestDto) {

        EmailResponseDto updatedEmail =
                emailService.updateEmail(id, emailRequestDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        updatedEmail
                ));
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<List<EmailResponseDto>>> getEmail() {

        List<EmailResponseDto> emails = emailService.getAllEmails();

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        emails
                )
        );
    }

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<EmailResponseDto>> getEmailById(
            @PathVariable Long id) {
        EmailResponseDto email = emailService.getEmailById(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        email
                )
        );
    }

}
