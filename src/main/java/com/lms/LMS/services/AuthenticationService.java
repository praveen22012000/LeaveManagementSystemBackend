package com.lms.LMS.services;

import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.repositories.EmployeeRepository;



import lombok.RequiredArgsConstructor;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

import java.time.Instant;

import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final EmployeeRepository employeeRepository;

    private final JavaMailSender mailSender;


    private final Map<String, OtpInfo> otpStorage = new HashMap<>();

    private static class OtpInfo {
        private final String otp;
        private final Instant expiry;

        public OtpInfo(String otp, Instant expiry) {
            this.otp = otp;
            this.expiry = expiry;
        }

        public String getOtp() { return otp; }
        public Instant getExpiry() { return expiry; }
    }

    public String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    // ------------------------------------------------------------
    // SEND OTP
    public void sendOtpToEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email is required");
        }

        // Check if email exists
        employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Email not registered"));

        // Generate OTP
        String otp = generateOtp();

        // Store for 5 minutes
        otpStorage.put(email, new OtpInfo(otp, Instant.now().plus(5, ChronoUnit.MINUTES)));

        // Send email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.");

        mailSender.send(message);
    }


    // ------------------------------------------------------------
    // VERIFY OTP
    public void verifyOtp(String email, String otp) {

        // Missing fields
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email is required");
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new MissingFieldException("OTP is required");
        }

        // Check email exists
        employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Email not registered"));

        OtpInfo info = otpStorage.get(email);

        if (info == null) {
            throw new UnauthorizedException("No OTP found. Please request OTP again.");
        }

        // Expired?
        if (Instant.now().isAfter(info.getExpiry())) {
            otpStorage.remove(email);
            throw new TokenExpiredException("OTP expired. Request new OTP.");
        }

        // Wrong OTP?
        if (!info.getOtp().equals(otp)) {
            throw new UnauthorizedException("Invalid OTP. Try again.");
        }

        // OTP verified
        otpStorage.remove(email);
    }
}