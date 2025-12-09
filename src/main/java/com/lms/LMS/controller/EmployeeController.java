package com.lms.LMS.controller;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.services.EmployeeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.COMPANY)
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/{companyId}/roles/{roleId}/employees")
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
}

