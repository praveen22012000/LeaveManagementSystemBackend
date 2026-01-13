package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.CompanyService;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.DepartmentService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.filters.AddDefaultCharsetFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.DEPARTMENT)
@RequiredArgsConstructor
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>>updateDepartment(@PathVariable Long id, @Valid @RequestBody DepartmentRequestDto departmentRequestDto) {

        DepartmentResponseDto updateDepartment = departmentService.updateDepartment(id, departmentRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.UPDATED_SUCCESSFULLY,
                updateDepartment
        ));
    }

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

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<DepartmentResponseDto>>> getAllDepartmentByCompanyId(
            @RequestParam Long companyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size
    )
    {


        Page<DepartmentResponseDto> departmentPage= departmentService.getDepartmentsByCompanyId(companyId,page,size);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        departmentPage));
    }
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

    @PostMapping(EndpointBundle.ADD)
    public ResponseWrapper<DepartmentResponseDto> addCompany(@Valid @RequestBody DepartmentRequestDto departmentRequestDto) {

        DepartmentResponseDto savedDepartment = departmentService.createDepartment(departmentRequestDto);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.CREATED.getCode(),
                ValidationMessage.SAVED_SUCCESSFUL,
                savedDepartment
        );
    }

    @GetMapping(EndpointBundle.GET_ALL_DEPARTMENT)
    public ResponseEntity<ResponseWrapper<List<DepartmentResponseDto>>> getAllDepartments()
    {
        List<DepartmentResponseDto> responseDtos= departmentService.getAllDepartment();

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.RETRIEVED,responseDtos));

    }

}
