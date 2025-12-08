package com.lms.LMS.controller;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.EMPLOYEE)
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<EmployeeResponseDto>>getUserById(@PathVariable Long id){

        EmployeeResponseDto dto=employeeService.getUserById(id);

        ResponseWrapper<EmployeeResponseDto> response = new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                RestApiResponseStatusCode.SUCCESS.getMessage(),
                dto
        );

        return ResponseEntity.ok(response);
    }

}
