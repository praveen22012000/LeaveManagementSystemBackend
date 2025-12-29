package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.LeavePolicyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_POLICY)
@RequiredArgsConstructor
public class LeavePolicyController {
    public final LeavePolicyService leavePolicyService;

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<LeavePolicyResponseDto>>> getAllLeavePolicies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size
    ) {

        Page<LeavePolicyResponseDto> leavePolicyPage = leavePolicyService.getAllLeavePolicies(page, size);

        ResponseWrapper<Page<LeavePolicyResponseDto>> response =
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        leavePolicyPage
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeavePolicyResponseDto>> leavePolicyGetById(@PathVariable Long id){
        LeavePolicyResponseDto dto=leavePolicyService.getLeavePolicyById(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        dto

                )
        );

    }

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteLeavePolicy(@PathVariable Long id) {

        leavePolicyService.deleteLeavePolicy(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }

    @PostMapping(EndpointBundle.CREATE_LEAVE_POLICY)
    public ResponseEntity<ResponseWrapper<LeavePolicyResponseDto>> addLeavePolicy(
            @Valid @RequestBody LeavePolicyRequestDto requestDto) {

        LeavePolicyResponseDto response =
                leavePolicyService.addLeavePolicy(requestDto);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(), // 2001
                        ValidationMessage.SAVED_SUCCESSFUL,
                        response
                )
        );
    }

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeavePolicyResponseDto>> updateLeavePolicy(
            @PathVariable Long id,
            @Valid @RequestBody LeavePolicyRequestDto leavePolicyRequestDto) {

        LeavePolicyResponseDto updatedLeavePolicy =
                leavePolicyService.updateLeavePolicy(id, leavePolicyRequestDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        updatedLeavePolicy
                ));
    }
}
