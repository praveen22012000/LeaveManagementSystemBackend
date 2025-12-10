package com.lms.LMS.controller;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.EMPLOYEES)
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping(EndpointBundle.EMPLOYEE_GETBYID)
    public ResponseEntity<ResponseWrapper<EmployeeResponseDto>>getUserById(@PathVariable Long id){

        EmployeeResponseDto dto=employeeService.getUserById(id);

        ResponseWrapper<EmployeeResponseDto> response = new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                RestApiResponseStatusCode.SUCCESS.getMessage(),
                dto
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping(EndpointBundle.EMPLOYEE_CREATE)
    public ResponseEntity<ResponseWrapper<EmployeeResponseDto>> addEmployee(
            @PathVariable Long companyId,
            @PathVariable Long departmentId,
            @PathVariable Long designationId,
            @PathVariable Long roleId,
            @RequestBody EmployeeResponseDto employeeResponseDto){

        EmployeeResponseDto addedEmployee = employeeService.addEmployee(companyId, departmentId, designationId, roleId, employeeResponseDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper<>(
                    RestApiResponseStatusCode.CREATED.getCode(),
                    ValidationMessage.SUCCESSFUL,
                    addedEmployee
            ));

        }

//    /api/v1/settings/employees?companyId=1
//    /api/v1/settings/employees?companyId=1&page=0&size=10
    @GetMapping(EndpointBundle.EMPLOYEE_GET_ALL)
    public ResponseEntity<?> getEmployees(
            @RequestParam(required = false) Long companyId,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        if (companyId == null) {
            throw new MissingParameterException(ValidationMessage.COMPANY_ID_MISS);
        }
        boolean companyExists = employeeService.companyExists(companyId);
        if (!companyExists) {
            throw new NoSuchElementException(ValidationMessage.COMPANY_ID_NOT_EXIST);
        }
        // Non-paginated request
        if (page == null || size == null) {
            List<EmployeeResponseDto> employees = employeeService.getAllEmployeesByCompany(companyId);

            if (employees.isEmpty()) {
                // Company exists but has no employees
                throw new NoSuchElementException(ValidationMessage.COMPANY_ID_EXIST_NOT_EMPLOYEE);
            }
            return ResponseEntity.ok(
                    new ResponseWrapper<>(
                            RestApiResponseStatusCode.SUCCESS.getCode(),
                            ValidationMessage.RETRIEVED,
                            employees
                    )
            );
        }
        // Paginated request
        if (size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if (page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<EmployeeResponseDto> employeePage = employeeService.getAllEmployees(companyId, pageable);

        if (employeePage.isEmpty()) {
            // Company exists but has no employees
            throw new NoSuchElementException(ValidationMessage.COMPANY_ID_EXIST_NOT_EMPLOYEE_FOR_PAGE);
        }
        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        employeePage
                )
        );
    }

    @DeleteMapping(EndpointBundle.EMPLOYEE_DELETE)
    public ResponseEntity<ResponseWrapper> deleteCompany(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
    @GetMapping(EndpointBundle.EMPLOYEE_GET)
    public ResponseEntity<ResponseWrapper<Page<EmployeeResponseDto>>>getAllEmployees(
            @PathVariable Long companyId,
            @PathVariable Long roleId,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    )
    {
        if ((page != null && size == null) || (page == null && size != null)) {
            throw new InvalidPageSizeException(ValidationMessage.PAGE_AND_SIZE_REQUIRED);
        }
        if (companyId == null || roleId == null) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_AND_ROLE_ID_REQUIRED);
        }

        if (page == null || size == null || page < 0 || size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_AND_SIZE );
        }

        if (page != null && page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }

        if (size != null && size < 1) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }

        Pageable pageable = (page != null && size != null)
                ? org.springframework.data.domain.PageRequest.of(page, size)
                : org.springframework.data.domain.PageRequest.of(0, Integer.MAX_VALUE);

        Page<EmployeeResponseDto> employeePage = employeeService.getEmployeesByRole(companyId,roleId,pageable);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        employeePage
                )
        );
    }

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
