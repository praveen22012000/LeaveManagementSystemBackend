package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_TYPE)
@RequiredArgsConstructor
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;

    @PostMapping(EndpointBundle.CREATE_LEAVETYPE)
    public ResponseEntity<LeaveTypeResponseDto> addLeaveType(
            @Valid @RequestBody LeaveTypeRequestDto requestDto) {

        LeaveTypeResponseDto response = leaveTypeService.addLeaveType(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
