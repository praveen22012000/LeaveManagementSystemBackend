package com.lms.LMS.controller;

import com.lms.LMS.services.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/test")
@RequiredArgsConstructor
public class TestController {
    private final TestService testService;

    // Protected endpoint
    @GetMapping("/protected")
    public String protectedEndpoint() {
        return testService.getProtectedMessage();
    }
}
