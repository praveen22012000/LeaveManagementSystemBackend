package com.lms.LMS.controller;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.EMPLOYEE)
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PutMapping
    public ResponseEntity<ResponseWrapper<Object>> updateEmployeeWithoutId() {
        throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER_MSG);
    }


    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<EmployeeResponseDto>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDto employeeRequestDto) {

        EmployeeResponseDto employeeResponse = employeeService.updateEmployee(id, employeeRequestDto);

        ResponseWrapper<EmployeeResponseDto> wrapper =
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),  // or whatever int value it represents
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        employeeResponse);

        return ResponseEntity.ok(wrapper);
    }

}
