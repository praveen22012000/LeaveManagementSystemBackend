package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.CompanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(EndpointBundle.COMPANY)
@RequiredArgsConstructor
public class CompanyController {


    @Autowired
    private CompanyService companyService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateCompany(
            @PathVariable Long id,
            @Valid @RequestBody CompanyRequestDto companyDto) {

        CompanyResponseDto updatedCompany = companyService.updateCompanyDetails(companyDto, id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        Map.of("company", updatedCompany)
                ));

    }


    @PostMapping(EndpointBundle.ADD)
    public ResponseWrapper<CompanyResponseDto> addCompany(
            @Valid @RequestBody CompanyRequestDto companyRequestDto) {  // Remove BindingResult

        CompanyResponseDto savedCompany = companyService.addCompany(companyRequestDto);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.CREATED.getCode(),
                ValidationMessage.SAVED_SUCCESSFUL,
                savedCompany  // Return DTO instead of request
        );
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<CompanyResponseDto>>> getAllCompanies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size
    ) {

        Page<CompanyResponseDto> companyPage = companyService.getAllCompanies(page, size);

        ResponseWrapper<Page<CompanyResponseDto>> response =
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        companyPage
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<CompanyResponseDto>> getCompanyById(@PathVariable Long id) {
        if (id == null) {
            throw new MissingParameterException(ValidationMessage.COMPANY_ID_MISSING);
        }

        CompanyResponseDto company = companyService.companyGetById(id);
        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        company
                )
        );
    }

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }

    @GetMapping(EndpointBundle.COMPANY_BY_EMPLOYEEID)
    public ResponseEntity<CompanyResponseDto> getCompanyByEmployee(@PathVariable Long employeeId) {
        CompanyResponseDto company = companyService.getCompanyByEmployeeId(employeeId);
        return ResponseEntity.ok(company);
    }

    @GetMapping(EndpointBundle.COMPANY_ME)
    public ResponseEntity<CompanyResponseDto> getMyCompany() {
        CompanyResponseDto company = companyService.getCompanyOfLoggedInEmployee();
        return ResponseEntity.ok(company);
    }


}
