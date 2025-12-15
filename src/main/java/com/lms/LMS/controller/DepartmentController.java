package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.DepartmentService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.filters.AddDefaultCharsetFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.DEPARTMENT)
@RequiredArgsConstructor
public class DepartmentController {
    @Autowired
    private final DepartmentService departmentService;

    @DeleteMapping
    public ResponseEntity<ResponseWrapper<Object>> deleteDepartmentWithoutId() {
        throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER);
    }
    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteDepartment(@PathVariable Long id){

    departmentService.deleteDepartment(id);
    return ResponseEntity.status(HttpStatus.OK). body(
            new ResponseWrapper<>(
                    RestApiResponseStatusCode.DELETED.getCode(),
                    ValidationMessage.DELETE_SUCCESS,
                    null
            )
    );
    }

}
