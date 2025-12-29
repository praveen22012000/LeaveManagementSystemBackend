package com.lms.LMS.exceptionHandlers;
//
public class LeavePolicyAlreadyExistsException extends RuntimeException {
    public LeavePolicyAlreadyExistsException(String message) {
        super(message);
    }
}
