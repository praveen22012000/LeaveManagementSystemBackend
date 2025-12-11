package com.lms.LMS.config;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.utils.ErrorCodes;
import com.lms.LMS.utils.ErrorDetails;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint
{
    @Autowired
    private ErrorCodes errorCodes;

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        String exceptionAttr = (String) request.getAttribute("exception");

        // Default values
        int statusCode = RestApiResponseStatusCode.UNAUTHORIZED.getCode(); // e.g., 4001
        String statusMessage = ValidationMessage.BAD_REQUEST;
        String errorMessage = authException.getMessage();
        String errorCode = errorCodes.getUnauthorized(); // Replace with your actual code for unauthorized

        // Customize messages based on exception attribute
        if (exceptionAttr != null) {
            switch (exceptionAttr) {
                case "TOKEN_EXPIRED" -> {
                    errorMessage = ValidationMessage.TOKEN_EXPIRED;
                    errorCode = errorCodes.getAccessRevoked();
                }
                case "INVALID_SIGNATURE" -> {
                    errorMessage = ValidationMessage.TOKEN_INVALID;
                    errorCode = errorCodes.getAccessRevoked();
                }
                case "TOKEN_MISSING" -> {
                    errorMessage = ValidationMessage.TOKEN_MISSING;
                    errorCode = errorCodes.getUnauthorized();
                }
            }
        }

        // Build ErrorDetails
        ErrorDetails detail = new ErrorDetails(
                new Date(),
                errorMessage,
                errorCode
        );

        // Build ResponseWrapper
        ResponseWrapper<List<ErrorDetails>> wrapper = new ResponseWrapper<>(
                statusCode,
                statusMessage,
                Collections.singletonList(detail)
        );

        // Set response
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        new ObjectMapper().writeValue(response.getOutputStream(), wrapper);
    }



}