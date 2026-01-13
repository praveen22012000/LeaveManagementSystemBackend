package com.lms.LMS.services;

import com.lms.LMS.enums.LeaveStatus;
import com.lms.LMS.repositories.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final LeaveRequestRepository leaveRequestRepository;

    @Override
    public long calculatePendingRequestByStatus(LeaveStatus status) {
        return leaveRequestRepository.countByStatusAndIsDeletedFalse(status);
    }

    @Override
    public long calculateTotalLeaveTaken() {
        return leaveRequestRepository
                .sumLeaveDurationByStatus(LeaveStatus.APPROVED);
    }

    @Override
    public long calculateRejectedRequestCount() {
        return leaveRequestRepository
                .countByStatusAndIsDeletedFalse(LeaveStatus.REJECTED);
    }

}
