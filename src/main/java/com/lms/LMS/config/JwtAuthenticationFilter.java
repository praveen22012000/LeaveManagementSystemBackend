package com.lms.LMS.config;

import com.lms.LMS.entities.Token;
import com.lms.LMS.repositories.TokenRepository;
import com.lms.LMS.services.EmployeeDetailsService;
import com.lms.LMS.services.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private EmployeeDetailsService employeeDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException
    {

        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7);
        String userEmail = null;

//        try {
//            userEmail = jwtService.extractUsername(jwt);
//
//            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//                UserDetails employeeDetails = employeeDetailsService.loadUserByUsername(userEmail);
//
//                if (jwtService.validateToken(jwt, userEmail))
//                {
//                    UsernamePasswordAuthenticationToken authToken =
//                            new UsernamePasswordAuthenticationToken(employeeDetails, null, employeeDetails.getAuthorities());
//                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                    SecurityContextHolder.getContext().setAuthentication(authToken);
//                }
//            }
        try {
            userEmail = jwtService.extractUsername(jwt);

            // Block revoked tokens
            Token tokenEntity = tokenRepository.findByToken(jwt).orElse(null);
            if (tokenEntity == null || tokenEntity.getRevoked()) {
                request.setAttribute("exception", "TOKEN_REVOKED");
                filterChain.doFilter(request, response);
                return;
            }

            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails employeeDetails = employeeDetailsService.loadUserByUsername(userEmail);

                if (jwtService.validateToken(jwt, userEmail)) {
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    employeeDetails, null, employeeDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }


        } catch (ExpiredJwtException e) {
            logger.warn("JWT token expired: {}", e.getMessage());
            request.setAttribute("exception", "TOKEN_EXPIRED");
        } catch (SignatureException e) {
            logger.warn("Invalid JWT signature: {}", e.getMessage());
            request.setAttribute("exception", "INVALID_SIGNATURE");
        } catch (Exception e) {
            logger.error("JWT authentication failed: {}", e.getMessage(), e);
            request.setAttribute("exception", "JWT_AUTH_FAILED");
        }

        filterChain.doFilter(request, response);
    }
}
