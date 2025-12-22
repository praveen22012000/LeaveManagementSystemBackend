package com.lms.LMS.controller;

import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmailService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.EMAIL)
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping(EndpointBundle.EMAIL_GET)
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
}
