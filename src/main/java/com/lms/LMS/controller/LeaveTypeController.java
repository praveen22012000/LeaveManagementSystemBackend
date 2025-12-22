package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.LEAVE_TYPE)
@RequiredArgsConstructor
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;


    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> deleteLeaveType(@PathVariable Long id) {

        leaveTypeService.deleteLeaveType(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        RestApiResponseStatusCode.SUCCESS.getMessage(),
                        null
                )
        );
    }
}