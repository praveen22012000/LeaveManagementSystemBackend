package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveApprovalRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.services.LeaveApprovalService;
import com.lms.LMS.utils.EndpointBundle;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.LEAVE_APPROVAL)
@RequiredArgsConstructor
public class LeaveApprovalController
{
    private final LeaveApprovalService leaveApprovalService;
    private final EmployeeRepository employeeRepository;

    @PostMapping(EndpointBundle.APPROVE)
    public ResponseEntity<String> approveLeave(
            @RequestBody LeaveApprovalRequestDto leaveApprovalRequestDto,
            @AuthenticationPrincipal UserDetails userDetails) {

        // Fetch the logged-in employee based on the email from UserDetails
        String email = userDetails.getUsername();
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        leaveApprovalService.approveLeave(leaveApprovalRequestDto, employee.getId());
        return ResponseEntity.ok("Leave request processed successfully.");
    }

    @GetMapping(EndpointBundle.GET_PENDING_APPROVAL)
    public ResponseEntity<List<LeaveRequestResponseDto>> getPendingApprovals(
            @AuthenticationPrincipal UserDetails userDetails) {

        String email = userDetails.getUsername();
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<LeaveRequestResponseDto> pendingRequests = leaveApprovalService.getPendingApprovals(employee.getId());
        return ResponseEntity.ok(pendingRequests);
    }
}
