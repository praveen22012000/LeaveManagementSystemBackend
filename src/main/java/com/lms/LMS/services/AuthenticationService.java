package com.lms.LMS.services;

import com.lms.LMS.dto.request.LoginDto;
import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.entities.Email;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Token;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.AuthenticationMapper;
import com.lms.LMS.repositories.EmailRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.TokenRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static com.lms.LMS.config.EmailConfig.createMailSender;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final EmployeeRepository employeeRepository;
    private final TokenRepository tokenRepository;
    private final AuthenticationMapper authenticationMapper;
    @Autowired(required = false)
    private JavaMailSender mailSender;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final EmailRepository emailRepository;

    private final Map<String, OtpInfo> otpStorage = new HashMap<>();

    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    // ---------------------- INTERNAL MODEL ----------------------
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
    // LOGIN
    @Transactional
    public AuthenticationResponseDto login(LoginDto request) {

        // Missing fields
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new MissingFieldException("Email field is missing");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new MissingFieldException("Password field is missing");
        }

        // Find employee
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));

        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        // Generate JWT
        String jwtToken = jwtService.generateToken(employee);

        // Save token
        Token token = new Token();
        token.setToken(jwtToken);
        token.setTokenType("Bearer");
        token.setEmployee(employee);
        token.setExpireAt(LocalDateTime.now().plusSeconds(jwtExpiration / 1000));
        tokenRepository.save(token);

        // Map employee -> response
        AuthenticationResponseDto response = authenticationMapper.toAuthenticationResponse(employee);
        response.setAccessToken(jwtToken);
        response.setExpiresIn(jwtExpiration / 1000);

        return response;
    }

    // ------------------------------------------------------------
    // SEND OTP
    public void sendOtpToEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email is required");
        }

        employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Email not registered"));

        // Generate OTP
        String otp = generateOtp();

        otpStorage.put(email,
                new OtpInfo(otp, Instant.now().plus(5, ChronoUnit.MINUTES)));

        // 🔹 Fetch email configuration from DB
        Email emailConfig = emailRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Email configuration not found"));

        // 🔹 Create MailSender dynamically
        JavaMailSender dynamicMailSender = createMailSender(emailConfig);

        // 🔹 Prepare email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setFrom(emailConfig.getSentEmail());
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.");

        // 🔹 Send
        dynamicMailSender.send(message);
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

    // ------------------------------------------------------------
    // LOGOUT
    @Transactional
    public void logout(String jwtToken) {

        Token token = tokenRepository.findByToken(jwtToken)
                .orElseThrow(() -> new TokenInvalidException("Invalid token"));

        if (token.getRevoked()) {
            throw new TokenAlreadyRevokedException("Token already revoked");
        }

        token.setRevoked(true);
        token.setRevokeAt(LocalDateTime.now());
        tokenRepository.save(token);
    }


    public void updatePassword(String email,String newPassword,String confirmPassword){
        if(!newPassword.equals(confirmPassword)){
            throw new CustomBadRequestException("Passwords do not match");
        }
        if(newPassword.length()<6){
            throw new CustomBadRequestException("Password length less than 6");
        }
        Employee employee = employeeRepository.findByEmail (email)
                .orElseThrow(()->new ResourceNotFoundException("No Account found for email : "+ email));

        if (passwordEncoder.matches(newPassword, employee.getPassword())) {
            throw new AlreadyExistsException("This password is already used for this account");
        }
        employee.setPassword(passwordEncoder.encode(newPassword));
        employeeRepository.save(employee);
    }
}