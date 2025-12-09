package com.lms.LMS.exceptionHandlers;

public class InvalidPageSizeException extends RuntimeException {
    public static final String INVALID_PAGE_SIZE_MSG = "Invalid Page or Size.";
    public InvalidPageSizeException(String message) {
        super(message);
    }
}