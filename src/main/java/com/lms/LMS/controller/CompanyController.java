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

@RestController
@RequestMapping(EndpointBundle.COMPANY)
public class CompanyController {
    @Autowired
    private ComapanyService comapanyService;

    @PostMapping(EndpointBundle.ADD)
    public ResponseWrapper<CompanyRequestDto> addCompany(
            @Valid @RequestBody CompanyRequestDto companyRequestDto,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            bindingResult.getFieldErrors().forEach(error -> {
                if (ValidationMessage.MISSING_PARAMETER.equals(error.getDefaultMessage())) {
                    throw new MissingFieldException(error.getField());
                }
            });
        }

        comapanyService.addCompany(companyRequestDto);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.CREATED.getCode(),
                ValidationMessage.SAVED_SUCCESSFUL,
                companyRequestDto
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
