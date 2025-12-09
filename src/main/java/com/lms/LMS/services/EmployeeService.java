package com.lms.LMS.services;

import org.springframework.web.HttpRequestMethodNotSupportedException;

public interface EmployeeService {
     void updatePassword(String email, String newPassword, String confirmPassword) throws HttpRequestMethodNotSupportedException;

}
