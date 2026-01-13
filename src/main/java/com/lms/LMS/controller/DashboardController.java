package com.lms.LMS.controller;

import com.lms.LMS.enums.LeaveStatus;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.DashboardService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.DASHBOARD)
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping(EndpointBundle.PENDING_CALCULATE)
    public ResponseEntity<ResponseWrapper<Long>> calculatePendingRequestByStatus(
            @PathVariable LeaveStatus status) {

        long total = dashboardService.calculatePendingRequestByStatus(status);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.PENDING_COUNT,
                        total
                )
        );
    }

    @GetMapping(EndpointBundle.TOTAL_LEAVE_TAKEN)
    public ResponseEntity<ResponseWrapper<Long>> calculateTotalLeaveTaken() {

        long total = dashboardService.calculateTotalLeaveTaken();

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.TOTAL_APPROVAL_LEAVE,
                        total
                )
        );
    }

    @GetMapping(EndpointBundle.REJECTED_CALCULATE)
    public ResponseEntity<ResponseWrapper<Long>> calculateRejectedRequestCount() {

        long total = dashboardService.calculateRejectedRequestCount();

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.REJECTED_COUNT,
                        total
                )
        );
    }


}
