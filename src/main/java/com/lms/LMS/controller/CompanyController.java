package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.services.ComapanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.COMPANY)
public class CompanyController {

    @Autowired
    private ComapanyService companyService;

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

        companyService.addCompany(companyRequestDto);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.CREATED.getCode(),
                ValidationMessage.SAVED_SUCCESSFUL,
                companyRequestDto
        );
    }
}
