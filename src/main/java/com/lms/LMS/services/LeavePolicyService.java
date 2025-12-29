package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface LeavePolicyService {
    Page<LeavePolicyResponseDto> getAllLeavePolicies(int page, int size);
    LeavePolicyResponseDto getLeavePolicyById(Long id);
    void deleteLeavePolicy(Long id);
    LeavePolicyResponseDto updateLeavePolicy(Long id, LeavePolicyRequestDto requestDto);
    LeavePolicyResponseDto addLeavePolicy(LeavePolicyRequestDto requestDto);
    }
