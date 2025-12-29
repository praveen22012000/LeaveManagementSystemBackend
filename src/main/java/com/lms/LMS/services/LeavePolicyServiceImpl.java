package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeavePolicyMapper;
import com.lms.LMS.repositories.LeavePolicyRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeavePolicyServiceImpl implements LeavePolicyService {

    private final LeavePolicyRepository leavePolicyRepository;
    private final LeavePolicyMapper leavePolicyMapper;

    @Override
    public Page<LeavePolicyResponseDto> getAllLeavePolicies(int page, int size) {

        // Validate page & size
        if (size <= 0 && page < 0) {
            throw new InvalidParameterException(
                    ValidationMessage.INVALID_PAGE_AND_SIZE
            );
        }

        if (size <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.INVALID_PAGE_SIZE_MSG
            );
        }

        if (page < 0) {
            throw new InvalidParameterException(
                    ValidationMessage.INVALID_PAGE_INDEX_MSG
            );
        }

        PageRequest pageable = PageRequest.of(page, size);

        Page<LeavePolicyResponseDto> result =
                leavePolicyRepository.findAll(pageable)
                        .map(leavePolicyMapper::toDto);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException(
                    ValidationMessage.LEAVE_POLICY_NOT_FOUND_ANY
            );
        }

        return result;
    }
}