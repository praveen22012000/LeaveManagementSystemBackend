package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;

public interface LeavePolicyService {
    LeavePolicyResponseDto updateLeavePolicy(Long id, LeavePolicyRequestDto requestDto);
}
