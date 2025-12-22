package com.lms.LMS.controllers;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DesignationService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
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
}
