package com.lms.LMS.controller;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.EMPLOYEE)
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/{companyId}/{departmentId}/{designationId}/{roleId}/add")
    public ResponseEntity<ResponseWrapper<EmployeeResponseDto>> addEmployee(
            @PathVariable Long companyId,
            @PathVariable Long departmentId,
            @PathVariable Long designationId,
            @PathVariable Long roleId,
            @RequestBody EmployeeRequestDto employeeRequestDto){

        //System.out.println("Received EmployeeRequestDto: " + employeeRequestDto);

        EmployeeResponseDto addedEmployee = employeeService.addEmployee(companyId, departmentId, designationId, roleId, employeeRequestDto);

        if(addedEmployee != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper<>(
                    RestApiResponseStatusCode.CREATED.getCode(),
                    ValidationMessage.SUCCESSFUL,
                    addedEmployee
            ));
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseWrapper<>(
                    RestApiResponseStatusCode.NO_CONTENT.getCode(),
                    ValidationMessage.SAVE_FAILED,
                    null
            ));
        }
    }
}

