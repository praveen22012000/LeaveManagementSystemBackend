package com.lms.LMS.config;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.JwtAuthenticationFailedException;
import com.lms.LMS.exceptionHandlers.TokenAlreadyRevokedException;
import com.lms.LMS.exceptionHandlers.TokenExpiredException;
import com.lms.LMS.exceptionHandlers.TokenInvalidException;
import com.lms.LMS.utils.ErrorCodes;
import com.lms.LMS.utils.ResponseWrapper;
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
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) {

        String exceptionAttr = (String) request.getAttribute("exception");

        if (exceptionAttr != null) {
            switch (exceptionAttr) {
                case "TOKEN_EXPIRED":
                    throw new TokenExpiredException("Token has expired. Login required.");
                case "INVALID_SIGNATURE":
                    throw new TokenInvalidException("Invalid JWT signature");
                case "JWT_AUTH_FAILED":
                    throw new JwtAuthenticationFailedException("JWT authentication failed");
                case "TOKEN_REVOKED":
                    throw new TokenAlreadyRevokedException("Token already revoked. Login required.");
                default:
                    throw new TokenInvalidException(authException.getMessage());
            }
        } else {
            throw new TokenInvalidException(authException.getMessage());
        }
    }
}
