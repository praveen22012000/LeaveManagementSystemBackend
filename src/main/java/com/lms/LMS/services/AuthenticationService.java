package com.lms.LMS.services;

import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.exceptionHandlers.TokenExpiredException;
import com.lms.LMS.exceptionHandlers.UnauthorizedException;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final JavaMailSender mailSender;
    private final EmployeeRepository employeeRepository;

    private final Map<String, OtpInfo> otpStorage = new HashMap<>();

    // ------------------ Internal OTP info model ------------------
    private static class OtpInfo {
        private final String otp;
        private final Instant expiry;

        public OtpInfo(String otp, Instant expiry) {
            this.otp = otp;
            this.expiry = expiry;
        }

        public String getOtp() {
            return otp;
        }

        public Instant getExpiry() {
            return expiry;
        }
    }

    // ---------------------- Generate OTP -------------------------
    public String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    // ---------------------- Send OTP -----------------------------
    public void VerifyOtpRequestOtp(String email) {

        // Validate missing email
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email field is missing");
        }

        // Validate email exists
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("No employee found with email: " + email));

        // Generate OTP
        String otp = generateOtp();

        // Store OTP + expiry time
        otpStorage.put(email, new OtpInfo(otp, Instant.now().plus(5, ChronoUnit.MINUTES)));

        // Send mail
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP for password reset is: " + otp);

        mailSender.send(message);
    }

    // ---------------------- Verify OTP ----------------------------
    public void verifyOtp(String email, String otp) {

        // Missing email or OTP
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email is required");
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new MissingFieldException("OTP is required");
        }

        // Check email exists in DB
        employeeRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("Email Not Registered"));

        OtpInfo info = otpStorage.get(email);

        // No OTP generated
        if (info == null) {
            throw new UnauthorizedException("No OTP found for this email");
        }

        // Check OTP expiry
        if (Instant.now().isAfter(info.getExpiry())) {
            otpStorage.remove(email);
            throw new TokenExpiredException("OTP expired. Please request a new OTP.");
        }

        // Check OTP mismatch
        if (!info.getOtp().equals(otp)) {
            throw new UnauthorizedException("Invalid OTP. Please try again.");
        }

        // OTP is correct – remove from storage
        otpStorage.remove(email);
    }
}
