package com.lms.LMS.config;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.utils.ResponseWrapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint
{
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        String errorMessage = "Unauthorized";
        String exceptionAttr = (String) request.getAttribute("exception");

        if (exceptionAttr != null) {
            if ("TOKEN_EXPIRED".equals(exceptionAttr)) {
                errorMessage = "Token has expired";
            } else if ("INVALID_SIGNATURE".equals(exceptionAttr)) {
                errorMessage = "Invalid JWT signature";
            } else if ("JWT_AUTH_FAILED".equals(exceptionAttr)) {
                errorMessage = "JWT authentication failed";
            }else if ("TOKEN_REVOKED".equals(exceptionAttr)) {
                errorMessage = "Token already revoked. Login required.";//Revoked
            }

        } else {
            errorMessage = authException.getMessage();
        }

        ResponseWrapper<Object> responseWrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.UNAUTHORIZED.getCode(),
                errorMessage,
                null);

        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(), responseWrapper);
    }
}
