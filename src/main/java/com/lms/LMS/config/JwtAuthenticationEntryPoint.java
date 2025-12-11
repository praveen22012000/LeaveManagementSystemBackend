package com.lms.LMS.config;

import com.lms.LMS.enums.RestApiResponseStatusCode;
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
@RestControllerAdvice
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint
{

    @Autowired
    private ErrorCodes errorCodes;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        String exceptionAttr = (String) request.getAttribute("exception");
        String errorMessage = "Unauthorized";
        int statusCode = 4001; // default for token issues

        if (exceptionAttr != null) {
            switch (exceptionAttr) {
                case "TOKEN_EXPIRED":
                    errorMessage = "Token has expired. Login required.";
                    break;
                case "INVALID_SIGNATURE":
                    errorMessage = "Invalid JWT signature";
                    break;
                case "JWT_AUTH_FAILED":
                    errorMessage = "JWT authentication failed";
                    break;
                case "TOKEN_REVOKED":
                    errorMessage = "Token already revoked. Login required.";
                    break;
                default:
                    errorMessage = authException.getMessage();
            }
        } else {
            errorMessage = authException.getMessage();
        }

        // Build same ResponseWrapper format as GlobalExceptionHandler
        ResponseWrapper<List<?>> responseWrapper = new ResponseWrapper<>(
                statusCode,
                errorMessage,
                Collections.singletonList(
                        Map.of(
                                "timestamp", new Date(),
                                "message", errorMessage,
                                "errorCode", errorCodes.getMissingField()
                        )
                )
        );

        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(), responseWrapper);
    }

}
