package com.lms.LMS.controller;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.request.NewPasswordRequestDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ErrorCodes;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.LOGIN)
@CrossOrigin
@RequiredArgsConstructor
public class AuthController {
    private final EmployeeService employeeService;

    @PutMapping("/putnewpassword")
    public ResponseEntity<ResponseWrapper<Object>> updatePassword(
            @Valid @RequestBody NewPasswordRequestDto newPasswordRequestDto)
            throws HttpRequestMethodNotSupportedException{
        employeeService.updatePassword(
                newPasswordRequestDto.getEmail(),
                newPasswordRequestDto.getNewPassword(),
                newPasswordRequestDto.getConfirmPassword()
        );

        var detail = new com.lms.LMS.utils.ErrorDetails(
                new java.util.Date(),
                ValidationMessage.UPDATED_SUCCESSFULLY + newPasswordRequestDto.getEmail(),
                null


        );

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        java.util.Collections.singletonList(detail)
                )
        );

    }
}
