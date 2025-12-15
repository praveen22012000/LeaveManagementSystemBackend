package com.lms.LMS.controller;

import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.DepartmentService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.DEPARTMENT)
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<DepartmentResponseDto>>getDepartmentById(@PathVariable Long id) {
        if (id ==null) {
            throw new MissingParameterException(ValidationMessage.DEPARTMENT_ID_MISSING);
        }

        DepartmentResponseDto dto=departmentService.departmentGetById(id);
        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        dto
                )
        );

    }
}
