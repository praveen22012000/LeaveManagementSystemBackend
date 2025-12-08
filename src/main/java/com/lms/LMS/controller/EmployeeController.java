package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yaml.snakeyaml.events.Event;

@RestController
@RequestMapping(EndpointBundle.EMPLOYEE)
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper> deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        ResponseWrapper response = new ResponseWrapper(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                "Employee deleted successfully",
                null
        );

        return ResponseEntity.ok(response);
    }
}
