package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import org.springframework.stereotype.Service;

@Service
public interface LeavePolicyService {
    LeavePolicyResponseDto getLeavePolicyById(Long id);
    void deleteLeavePolicy(Long id);
}
