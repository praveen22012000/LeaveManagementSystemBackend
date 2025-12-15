package com.lms.LMS.controller;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DepartmentService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.DEPARTMENT)
public class DepartmentController {
    private final DepartmentService departmentService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>>updateDepartment(@PathVariable Long id, @Valid @RequestBody DepartmentRequestDto departmentRequestDto) {

        DepartmentResponseDto updateDepartment = departmentService.updateDepartment(id, departmentRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.UPDATED_SUCCESSFULLY,
                updateDepartment
        ));
    }
}
