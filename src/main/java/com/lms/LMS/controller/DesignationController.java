package com.lms.LMS.controller;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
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
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<DesignationResponseDto>>getDesignationById(@PathVariable Long id) {
        if (id ==null) {
            throw new MissingParameterException(ValidationMessage.DESIGNATION_NOT_FOUND);
        }

        DesignationResponseDto dto=designationService.designationGetById(id);
        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        dto
                )
        );
    }
    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteDesignation(@PathVariable Long id) {
        designationService.deleteDesignation(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }

}
