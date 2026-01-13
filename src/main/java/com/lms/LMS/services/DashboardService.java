package com.lms.LMS.services;

import com.lms.LMS.enums.LeaveStatus;

public interface DashboardService {

    long calculatePendingRequestByStatus(LeaveStatus status);

    long calculateRejectedRequestCount();

    long calculateTotalLeaveTaken();
}

