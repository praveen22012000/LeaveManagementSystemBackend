package com.lms.LMS.controller;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DesignationService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.DESIGNATION)
@RequiredArgsConstructor
public class DesignationController {

    private final DesignationService designationService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateDesignation(
            @PathVariable Long id,
            @Valid @RequestBody DesignationRequestDto designationRequestDto) {

        // Call service with the correct request DTO
        DesignationResponseDto updateDesignation = designationService.updateDesignation(id, designationRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.UPDATED_SUCCESSFULLY,
                updateDesignation
        ));
    }

}
