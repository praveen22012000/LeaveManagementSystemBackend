package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LoginDto;
import com.lms.LMS.dto.request.NewPasswordRequestDto;
import com.lms.LMS.dto.request.SendOtpRequest;
import com.lms.LMS.dto.request.VerifyOtpRequestDto;
import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.TokenMissingException;
import com.lms.LMS.services.AuthenticationService;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(EndpointBundle.AUTH)
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthenticationController
{
    @Autowired
    private AuthenticationService authenticationService;
    @Autowired
    private  EmployeeService employeeService;

    @PostMapping(EndpointBundle.LOGIN)
    public ResponseEntity<ResponseWrapper<AuthenticationResponseDto>> login(@Valid @RequestBody LoginDto request)
    {
        AuthenticationResponseDto response = authenticationService.login(request);

        ResponseWrapper<AuthenticationResponseDto> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                RestApiResponseStatusCode.SUCCESS.getMessage(),
                response);

        return ResponseEntity.ok(wrapper);
    }

    @PostMapping(EndpointBundle.LOGOUT)
    public ResponseEntity<ResponseWrapper<String>> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new TokenMissingException("Missing or invalid Authorization header");
        }

        String jwtToken = authHeader.substring(7);

        authenticationService.logout(jwtToken);

        ResponseWrapper<String> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                RestApiResponseStatusCode.SUCCESS.getMessage(),
                "Token revoked successfully"
        );
        return ResponseEntity.ok(wrapper);
    }

    @PutMapping(EndpointBundle.UPDATE)
    public ResponseEntity<ResponseWrapper<Object>> updatePassword(
            @Valid @RequestBody NewPasswordRequestDto newPasswordRequestDto)
            throws HttpRequestMethodNotSupportedException {
        authenticationService.updatePassword(
                newPasswordRequestDto.getEmail(),
                newPasswordRequestDto.getNewPassword(),
                newPasswordRequestDto.getConfirmPassword()
        );

        var detail = new com.lms.LMS.utils.ErrorDetails(
                new java.util.Date(),
                ValidationMessage.UPDATED_SUCCESSFULLY + newPasswordRequestDto.getEmail(),
                null


        );

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        java.util.Collections.singletonList(detail)
                )
        );

    }

    @PostMapping(EndpointBundle.OTP)
    public ResponseEntity<ResponseWrapper<?>> sendOtp(@Valid @RequestBody SendOtpRequest request) {

        authenticationService.sendOtpToEmail(request.getEmail());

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