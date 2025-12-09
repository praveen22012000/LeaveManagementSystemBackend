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
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.EMPLOYEE)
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

            return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper<>(
                    RestApiResponseStatusCode.CREATED.getCode(),
                    ValidationMessage.SUCCESSFUL,
                    addedEmployee
            ));

        }

//    /api/v1/settings/employees?companyId=1
//    /api/v1/settings/employees?companyId=1&page=0&size=10
    @GetMapping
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

    @DeleteMapping(EndpointBundle.ID)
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

}
