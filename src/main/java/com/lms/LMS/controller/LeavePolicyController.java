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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_POLICY)
@RequiredArgsConstructor
public class LeavePolicyController {
    private final LeavePolicyService leavePolicyService;


    //add Leave policy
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
}
