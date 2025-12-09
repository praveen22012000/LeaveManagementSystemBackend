
package com.lms.LMS.controller;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.ComapanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.COMPANY)
@RequiredArgsConstructor
public class CompanyController {

    private final ComapanyService comapanyService;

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
}
