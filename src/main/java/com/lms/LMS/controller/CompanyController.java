// Modified CompanyController.java
package com.lms.LMS.controller;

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

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        Map.of("company", updatedCompany)
                ));
    }
}