//package com.lms.LMS.controller;
//
//import com.lms.LMS.dto.response.CompanyResponseDto;
//import com.lms.LMS.enums.RestApiResponseStatusCode;
//import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
//import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
//import com.lms.LMS.services.ComapanyService;
//import com.lms.LMS.utils.EndpointBundle;
//import com.lms.LMS.utils.ResponseWrapper;
//import com.lms.LMS.utils.ValidationMessage;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping(EndpointBundle.COMPANY)
//@RequiredArgsConstructor
//public class CompanyController {
//
//    private final ComapanyService comapanyService;
//
//    @GetMapping
//    public ResponseEntity<ResponseWrapper<Page<CompanyResponseDto>>> getAllCompanies(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size
//    ) {
//
//        // Validate page size
//        if (size <= 0) {
//            throw new InvalidPageSizeException(
//                    InvalidPageSizeException.INVALID_PAGE_SIZE_MSG
//            );
//        }
//
//        if (page < 0) {
//            throw new InvalidPageSizeException(
//                    InvalidPageSizeException.INVALID_PAGE_SIZE_MSG
//            );
//        }
//
//
//        Pageable pageable = PageRequest.of(page, size);
//        Page<CompanyResponseDto> companyPage = comapanyService.getAllCompanies(pageable);
//
//        // If no data found, throw exception
//        if (companyPage.isEmpty()) {
//            throw new ResourceNotFoundException();
//        }
//
//        // Wrap response
//        ResponseWrapper<Page<CompanyResponseDto>> response =
//                new ResponseWrapper<>(
//                        RestApiResponseStatusCode.SUCCESS.getCode(),
//                        ValidationMessage.RETRIEVED,
//                        companyPage
//                );
//
//        return ResponseEntity.ok(response);
//    }
//}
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
