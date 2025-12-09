package com.lms.LMS.controller;

import com.lms.LMS.dto.request.SendOtpRequest;
import com.lms.LMS.dto.request.VerifyOtpRequestDto;
import com.lms.LMS.services.OTPService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ErrorDetails;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping(EndpointBundle.AUTH)
@RequiredArgsConstructor
public class AuthController {
    private final OTPService otpService;

    @PostMapping(EndpointBundle.OTP)
    public ResponseEntity<ResponseWrapper<?>> sendOtp(@Valid @RequestBody SendOtpRequest request) {

        otpService.sendOtpToEmail(request.getEmail());

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        RestApiResponseStatusCode.SUCCESS.getMessage(),
                        Map.of("message", ValidationMessage.EMAIL_NOT_EMPTY,
                                "email", request.getEmail())
                )
        );
    }


    @PostMapping(EndpointBundle.OTP_VERIFY)
    public ResponseEntity<ResponseWrapper<?>> verifyOtp(
            @Valid @RequestBody VerifyOtpRequestDto request) {

        otpService.verifyOtp(request.getEmail(), request.getOtp());

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        RestApiResponseStatusCode.SUCCESS.getMessage(),
                        Map.of(
                                "message", ValidationMessage.SUCCESSFUL,
                                "verified", true
                        )
                )
        );
    }

}


