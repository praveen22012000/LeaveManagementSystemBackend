package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveApprovalRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.enums.LeaveStatus;
import com.lms.LMS.mapper.LeaveRequestMapper;
import com.lms.LMS.repositories.EmployeeLeaveAllocationRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.LeaveApprovalRepository;
import com.lms.LMS.repositories.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveApprovalServiceImpl implements LeaveApprovalService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveApprovalRepository leaveApprovalRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveRequestMapper leaveRequestMapper;
    private final EmployeeLeaveAllocationRepository allocationRepository;

    @Override
    @Transactional
    public void approveLeave(LeaveApprovalRequestDto dto, Long approverId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(dto.getLeaveRequestId())
                .orElseThrow(() -> new RuntimeException("Leave Request not found"));

        Employee approver = employeeRepository.findById(approverId)
                .orElseThrow(() -> new RuntimeException("Approver not found"));

        // Validate if the approver is authorized (either TO or in CC)
        boolean isToRecipient = leaveRequest.getToEmail().getId().equals(approverId);
        boolean isCcRecipient = leaveRequest.getCcEmails().stream()
                .map(LeaveRequestCc::getEmployee)
                .anyMatch(e -> e.getId().equals(approverId));

        if (!isToRecipient && !isCcRecipient) {
            throw new RuntimeException("You are not authorized to approve/reject this leave request");
        }

        // Save approval decision
        LeaveApproval approval = new LeaveApproval();
        approval.setLeaveRequest(leaveRequest);
        approval.setApprover(approver);
        approval.setStatus(dto.getStatus());
        approval.setComments(dto.getReason());
        leaveApprovalRepository.save(approval);

        // If Approver is the TO recipient, update the main request status
        if (isToRecipient) {
            if (dto.getStatus() == LeaveStatus.APPROVED) {
                // Deduct leave balance
                int year = leaveRequest.getStartDate().getYear();
                EmployeeLeaveAllocation allocation = allocationRepository
                        .findByEmployeeIdAndLeaveTypeIdAndYear(leaveRequest.getEmployee().getId(),
                                leaveRequest.getLeaveType().getId(), year)
                        .orElseThrow(
                                () -> new RuntimeException("Leave allocation not found for this leave type and year"));

                int totalAvailable = allocation.getAllocatedDays() + allocation.getCarriedForwardDays();
                int remaining = totalAvailable - allocation.getUsedDays();

                if (remaining < leaveRequest.getLeaveDuration()) {
                    throw new RuntimeException("Insufficient leave balance. Available: " + remaining + ", Requested: "
                            + leaveRequest.getLeaveDuration());
                }

                allocation.setUsedDays(allocation.getUsedDays() + leaveRequest.getLeaveDuration());
                allocationRepository.save(allocation);
            }

            leaveRequest.setStatus(dto.getStatus());
            leaveRequestRepository.save(leaveRequest);
        }
    }

    @Override
    public List<LeaveRequestResponseDto> getPendingApprovals(Long approverId) {
        List<LeaveRequest> requests = leaveRequestRepository.findPendingRequestsForApprover(approverId);
        return requests.stream()
                .map(leaveRequestMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
