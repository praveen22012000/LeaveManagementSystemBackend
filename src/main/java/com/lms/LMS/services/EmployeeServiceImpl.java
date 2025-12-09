package com.lms.LMS.services;

import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.CustomBadRequestException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder passwordEncoder;


    @Override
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
