package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface LeavePolicyService {
    Page<LeavePolicyResponseDto> getAllLeavePolicies(int page, int size);
}
