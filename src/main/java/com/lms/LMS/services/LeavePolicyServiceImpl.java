package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeavePolicyMapper;
import com.lms.LMS.repositories.LeavePolicyRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeavePolicyServiceImpl implements LeavePolicyService {
    private final LeavePolicyMapper leavePolicyMapper;
    private final LeavePolicyRepository leavePolicyRepository;

    @Override
   public LeavePolicyResponseDto getLeavePolicyById(Long id){
        LeavePolicy leavePolicy=leavePolicyRepository.findById(id).
                orElseThrow(()->
                        new ResourceNotFoundException
                                (
                                        ValidationMessage.LEAVE_POLICY_NOT_FOUND
                                )
                );
        return leavePolicyMapper.toResponseDto(leavePolicy);

    }

    @Override
    public void deleteLeavePolicy(Long id) {

        if (id == null || id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.INVALID_ID
            );
        }

        LeavePolicy leavePolicy = leavePolicyRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_POLICY_NOT_FOUND
                        ));


        // Soft delete
        leavePolicy.setIsDeleted(true);
        leavePolicyRepository.save(leavePolicy);

    }
}
