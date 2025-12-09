package com.lms.LMS.controller;

import com.lms.LMS.dto.request.SendOtpRequest;
import com.lms.LMS.dto.request.VerifyOtpRequestDto;
import com.lms.LMS.services.AuthenticationService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(EndpointBundle.AUTH)
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping(EndpointBundle.OTP)
    public ResponseEntity<ResponseWrapper<?>> sendOtp(@Valid @RequestBody SendOtpRequest request) {

        authenticationService.VerifyOtpRequestOtp(request.getEmail());

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        RestApiResponseStatusCode.SUCCESS.getMessage(),
                        Map.of("message", ValidationMessage.SUCCESSFUL,
                                "email", request.getEmail())
                )
        );
    }


    @PostMapping(EndpointBundle.OTP_VERIFY)
    public ResponseEntity<ResponseWrapper<?>> verifyOtp(
            @Valid @RequestBody VerifyOtpRequestDto request) {

        authenticationService.verifyOtp(request.getEmail(), request.getOtp());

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


