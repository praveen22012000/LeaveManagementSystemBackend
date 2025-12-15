package com.lms.LMS.exceptionHandlers;

public class JwtAuthenticationFailedException extends RuntimeException {
    public JwtAuthenticationFailedException(String message) {
        super(message);
    }
}
