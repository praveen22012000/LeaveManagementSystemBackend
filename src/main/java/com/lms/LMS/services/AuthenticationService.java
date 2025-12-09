package com.lms.LMS.services;

import com.lms.LMS.dto.request.LoginDto;
import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.exceptionHandlers.TokenExpiredException;
import com.lms.LMS.exceptionHandlers.UnauthorizedException;
import com.lms.LMS.entities.Token;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.exceptionHandlers.TokenAlreadyRevokedException;
import com.lms.LMS.exceptionHandlers.TokenInvalidException;
import com.lms.LMS.mapper.AuthenticationMapper;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.lms.LMS.repositories.TokenRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Component
public class AuthenticationService {

    @Autowired
    private EmployeeRepository employeeRepository;
    private final JavaMailSender mailSender;
    private final EmployeeRepository employeeRepository;

    @Autowired
    private TokenRepository tokenRepository;
    private final Map<String, OtpInfo> otpStorage = new HashMap<>();

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    // ------------------ Internal OTP info model ------------------
    private static class OtpInfo {
        private final String otp;
        private final Instant expiry;

    @Autowired
    private JwtService jwtService;
        public OtpInfo(String otp, Instant expiry) {
            this.otp = otp;
            this.expiry = expiry;
        }

    @Autowired
    private AuthenticationMapper authenticationMapper;
        public String getOtp() {
            return otp;
        }

    @Value("${jwt.expiration}")
    private Long jwtExpiration;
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
    @Transactional
    public AuthenticationResponseDto login(LoginDto request)
    {
        // Find user by email
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Invalid credentials"
                ));

        // Validate missing email
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email field is missing");
        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        // Validate email exists
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("No employee found with email: " + email));
        // Generate JWT token using User object
        String jwtToken = jwtService.generateToken(employee);

        // Generate OTP
        String otp = generateOtp();
        // Save token
        Token token = new Token();
        token.setToken(jwtToken);
        token.setTokenType("Bearer");
        token.setEmployee(employee);
        token.setExpireAt(LocalDateTime.now().plusSeconds(jwtExpiration / 1000));
        // token.setRevoked(false);
        tokenRepository.save(token);

        // Store OTP + expiry time
        otpStorage.put(email, new OtpInfo(otp, Instant.now().plus(5, ChronoUnit.MINUTES)));
        // Map employee to response
        AuthenticationResponseDto response=authenticationMapper.toAuthenticationResponse(employee);

        // Send mail
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP for password reset is: " + otp);
        // Set token details
        response.setAccessToken(jwtToken);
        response.setExpiresIn(jwtExpiration / 1000);

        mailSender.send(message);
        return response;
    }

    // ---------------------- Verify OTP ----------------------------
    public void verifyOtp(String email, String otp) {
    @Transactional
    public void logout(String jwtToken) {
        Token token = tokenRepository.findByToken(jwtToken)
                .orElseThrow(() -> new TokenInvalidException("Invalid token"));

        // Missing email or OTP
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email is required");
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new MissingFieldException("OTP is required");
        if (token.is_revoked()) {
            throw new TokenAlreadyRevokedException("Token Already Revoked");
        }

        // Check email exists in DB
        employeeRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("Email Not Registered"));
        token.set_revoked(true);
        token.setRevokeAt(LocalDateTime.now());
        tokenRepository.save(token);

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
