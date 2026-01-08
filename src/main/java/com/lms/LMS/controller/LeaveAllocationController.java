package com.lms.LMS.controller;

import com.lms.LMS.services.LeaveAllocationService;
import com.lms.LMS.utils.EndpointBundle;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.entities.Employee;

@RestController
@RequestMapping(EndpointBundle.LEAVE_ALLOCATION)
@RequiredArgsConstructor
public class LeaveAllocationController {

    private final LeaveAllocationService leaveAllocationService;
    private final EmployeeRepository employeeRepository;

    @PostMapping(EndpointBundle.LEAVE_ALLOCATE)
    public ResponseEntity<String> allocateLeaves(@RequestParam(required = false) Integer year) {
        leaveAllocationService.allocateLeavesForYear(year);
        return ResponseEntity.ok("Leaves allocated successfully for year: " + (year != null ? year : "Current Year"));
    }

    @PostMapping(EndpointBundle.LEAVE_CARRY_FORWARD)
    public ResponseEntity<String> processCarryForward(
            @org.springframework.web.bind.annotation.RequestBody com.lms.LMS.dto.request.CarryForwardRequestDto dto) {
        leaveAllocationService.processCarryForward(dto);
        return ResponseEntity
                .ok("Carry forward processed successfully from " + dto.getFromYear() + " to " + dto.getToYear());
    }

    @org.springframework.web.bind.annotation.GetMapping(EndpointBundle.LEAVE_BALANCE)
    public ResponseEntity<com.lms.LMS.dto.response.LeaveBalanceResponseDto> getMyBalance(
            @RequestParam(required = false) Integer year,
            org.springframework.security.core.Authentication authentication) {
        String email = authentication.getName();
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return ResponseEntity.ok(leaveAllocationService.getEmployeeLeaveBalance(employee.getId(), year));
    }

    @org.springframework.web.bind.annotation.GetMapping(EndpointBundle.LEAVE_BALANCE_EM)
    public ResponseEntity<com.lms.LMS.dto.response.LeaveBalanceResponseDto> getEmployeeBalance(
            @org.springframework.web.bind.annotation.PathVariable Long employeeId,
            @RequestParam(required = false) Integer year) {
        return ResponseEntity.ok(leaveAllocationService.getEmployeeLeaveBalance(employeeId, year));
    }

    @org.springframework.web.bind.annotation.GetMapping("/all")
    public ResponseEntity<java.util.List<com.lms.LMS.dto.response.LeaveBalanceResponseDto>> getAllAllocations(
            @RequestParam(required = false) Integer year) {
        return ResponseEntity.ok(leaveAllocationService.getAllAllocations(year));
    }
}
