package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.ComapanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.ComapanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    private final ComapanyService comapanyService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateCompany(
            @PathVariable Long id,
            @Valid @RequestBody CompanyRequestDto companyDto) {

        CompanyRequestDto updatedCompany = comapanyService.updateCompanyDetails(companyDto, id);
    @Autowired
    private ComapanyService comapanyService;

    @PostMapping(EndpointBundle.ADD)
    public ResponseWrapper<CompanyResponseDto> addCompany(
            @Valid @RequestBody CompanyRequestDto companyRequestDto) {  // Remove BindingResult

        CompanyResponseDto savedCompany = comapanyService.addCompany(companyRequestDto);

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

        Page<CompanyResponseDto> companyPage = comapanyService.getAllCompanies(page, size);

        ResponseWrapper<Page<CompanyResponseDto>> response =
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        companyPage
                );

        return ResponseEntity.ok(response);
    }

//    @GetMapping(EndpointBundle.ID)
//    public ResponseEntity<ResponseWrapper<CompanyResponseDto>> getCompanyById(@PathVariable Long id) {
//        CompanyResponseDto company = comapanyService.companyGetById(id);
//
//        return ResponseEntity.status(HttpStatus.OK).body(
//                new ResponseWrapper<>(
//                        RestApiResponseStatusCode.SUCCESS.getCode(),
//                        ValidationMessage.RETRIEVED,
//                        company
//                )
//        );
//    }

    //http://localhost:8081/api/v1/settings/company/1
    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<CompanyResponseDto>> getCompanyById(@PathVariable Long id) {
        if (id == null) {
            throw new MissingParameterException(ValidationMessage.COMPANY_ID_MISSING);
        }

        CompanyResponseDto company = comapanyService.companyGetById(id);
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
        comapanyService.deleteCompany(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
}

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        Map.of("company", updatedCompany)
                ));
    }
}