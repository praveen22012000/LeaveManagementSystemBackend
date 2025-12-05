package com.lms.LMS.exceptionHandlers;

public class InvalidEndpointException extends RuntimeException {
    public InvalidEndpointException(String message) {
        super(message);
    }
}
