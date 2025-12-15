package com.lms.LMS.controller;

import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.DepartmentService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.DEPARTMENT)
public class DepartmentController
{
    @Autowired
    public DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<DepartmentResponseDto>>> getAllDepartmentByCompanyId(
            @RequestParam Long companyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size
    )
    {
        if(companyId==null)
        {
            throw new MissingParameterException("companyId can not be null");
        }

        Page<DepartmentResponseDto> departmentPage= departmentService.getDepartmentsByCompanyId(companyId,page,size);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        departmentPage));
    }
}
