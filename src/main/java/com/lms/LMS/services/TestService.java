package com.lms.LMS.services;

import org.springframework.stereotype.Service;

@Service
public class TestService {

    // Simple method to return a message
    public String getProtectedMessage() {
        return "You have accessed a protected endpoint successfully!";
    }
}
