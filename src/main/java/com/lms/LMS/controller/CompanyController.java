package com.lms.LMS.controller;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.ComapanyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.COMPANY)
public class CompanyController {
    @Autowired
    private ComapanyService comapanyService;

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

    //http://localhost:8081/api/v1/settings/company?id=1
    @GetMapping
    public ResponseEntity<ResponseWrapper<CompanyResponseDto>> getCompanyById(@RequestParam(required = false) Long id) {
        if (id == null) {
            throw new MissingParameterException("Company ID is required but missing or invalid parameter");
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
}
