package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(EndpointBundle.LEAVETYPE)
@RequiredArgsConstructor
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;
    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateLeaveType(
            @PathVariable Long id,
            @Valid @RequestBody LeaveTypeRequestDto leaveTypeDto) {

        LeaveTypeResponseDto updatedLeaveType =
                leaveTypeService.updateLeaveType(id, leaveTypeDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        Map.of("leaveType", updatedLeaveType)
                ));
    }}
