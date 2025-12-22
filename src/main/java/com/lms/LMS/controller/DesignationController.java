// Updated DesignationController.java
package com.lms.LMS.controller;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DesignationService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping(EndpointBundle.DESIGNATION)
@RequiredArgsConstructor
public class DesignationController {

    private final DesignationService designationService;

    @PostMapping(EndpointBundle.DESIGNATION_ADD)
    public ResponseWrapper<DesignationResponseDto> addDesignation(
            @Valid @RequestBody DesignationRequestDto designationRequestDto) {

        DesignationResponseDto savedDesignation = designationService.addDesignation(designationRequestDto);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.CREATED.getCode(),
                ValidationMessage.SAVED_SUCCESSFUL,
                savedDesignation
        );
    }

    @GetMapping
    public ResponseWrapper<Page<DesignationResponseDto>> getAllDesignations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0) {
            throw new RuntimeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }
        if (size <= 0) {
            throw new RuntimeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<DesignationResponseDto> designations = designationService.getAllDesignations(pageable);

        return new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.RETRIEVED,
                designations
        );
    }
}