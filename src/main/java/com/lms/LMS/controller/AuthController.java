package com.lms.LMS.controller;

import com.lms.LMS.services.OTPService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ErrorDetails;
import com.lms.LMS.enums.RestApiResponseStatusCode;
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
@RequestMapping(EndpointBundle.LOGIN)
@RequiredArgsConstructor
public class AuthController {
    private final OTPService otpService;

    @PostMapping(EndpointBundle.)
    public ResponseEntity<ResponseWrapper<?>> sendOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");

        // Service handles: missing email, invalid email, user not found, OTP sending issues
        otpService.sendOtpToEmail(email);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        RestApiResponseStatusCode.SUCCESS.getMessage(),
                        Map.of("email", email)
                )
        );
    }

    @PostMapping(EndpointBundle.OTP_VERIFY)
    public ResponseEntity<ResponseWrapper<?>> verifyOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String otp = request.get("otp");

        // Service handles: missing email, invalid email, missing OTP, invalid OTP, OTP expired
        otpService.verifyOtp(email, otp);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        2001,
                        "OTP Verification Successful",
                        null
                )
        );
    }


}