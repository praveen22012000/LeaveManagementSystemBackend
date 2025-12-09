package com.lms.LMS.services;

import com.lms.LMS.dto.request.LoginDto;
import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Token;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.exceptionHandlers.TokenAlreadyRevokedException;
import com.lms.LMS.exceptionHandlers.TokenInvalidException;
import com.lms.LMS.mapper.AuthenticationMapper;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.TokenRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AuthenticationService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationMapper authenticationMapper;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;


    @Transactional
    public AuthenticationResponseDto login(LoginDto request)
    {
        // Find user by email
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Invalid credentials"
                ));

        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        // Generate JWT token using User object
        String jwtToken = jwtService.generateToken(employee);

        // Save token
        Token token = new Token();
        token.setToken(jwtToken);
        token.setTokenType("Bearer");
        token.setEmployee(employee);
        token.setExpireAt(LocalDateTime.now().plusSeconds(jwtExpiration / 1000));
        // token.setRevoked(false);
        tokenRepository.save(token);

        // Map employee to response
        AuthenticationResponseDto response=authenticationMapper.toAuthenticationResponse(employee);

        // Set token details
        response.setAccessToken(jwtToken);
        response.setExpiresIn(jwtExpiration / 1000);

        return response;
    }

    @Transactional
    public void logout(String jwtToken) {
        Token token = tokenRepository.findByToken(jwtToken)
                .orElseThrow(() -> new TokenInvalidException("Invalid token"));

        if (token.is_revoked()) {
            throw new TokenAlreadyRevokedException("Token Already Revoked");
        }

        token.set_revoked(true);
        token.setRevokeAt(LocalDateTime.now());
        tokenRepository.save(token);

    }
}
