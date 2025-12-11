package com.lms.LMS.exceptionHandlers;

public class AlreadyUpdatedException extends RuntimeException {
    public AlreadyUpdatedException(String message) {
        super(message);
    }
}
