package com.lms.LMS.services;

import com.lms.LMS.entities.Employee;
import com.lms.LMS.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmployeeDetailsService employeeDetailsService;

    public String generateToken(Employee employee) {

        EmployeeDetails employeeDetails = new EmployeeDetails(employee);

        return jwtUtil.generateToken(employeeDetails);
    }

    public String extractUsername(String token) {
        return jwtUtil.extractUsername(token);
    }

    public Boolean validateToken(String token, String email) {
//        UserDetails userDetails = User.withUsername(username)
//                .password("")
//                .authorities("USER")
//                .build();
        UserDetails userDetails= employeeDetailsService.loadUserByUsername(email);

        return jwtUtil.validateToken(token, userDetails);
    }
}
