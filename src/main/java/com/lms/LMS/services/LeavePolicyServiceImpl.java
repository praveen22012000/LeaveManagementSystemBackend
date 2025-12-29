package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.LeavePolicyAlreadyExistsException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeavePolicyMapper;
import com.lms.LMS.repositories.LeavePolicyRepository;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeavePolicyServiceImpl implements LeavePolicyService {
    private final LeavePolicyRepository leavePolicyRepository;
    private final LeaveTypeRepository leaveTypeRepository;
    private final LeavePolicyMapper leavePolicyMapper;

    @Override
    public LeavePolicyResponseDto addLeavePolicy(LeavePolicyRequestDto requestDto) {

        LeaveType leaveType = leaveTypeRepository
                .findById(requestDto.getLeaveTypeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_TYPE_NOT_FOUND
                        ));

        // Check if leave policy already exists for this leave type
        leavePolicyRepository.findByLeaveTypeId(requestDto.getLeaveTypeId())
                .ifPresent(existingPolicy -> {
                    throw new LeavePolicyAlreadyExistsException(
                            "Leave policy already exists for this leave type"
                    );
                });

        LeavePolicy leavePolicy = new LeavePolicy();
        leavePolicy.setLeaveType(leaveType);
        leavePolicy.setMinExperience(requestDto.getMinExperience());
        leavePolicy.setMaxExperience(requestDto.getMaxExperience());
        leavePolicy.setDaysAllowed(requestDto.getDaysAllowed());
        leavePolicy.setCarryForwardAllowed(requestDto.getCarryForwardAllowed());

        // Max Carry Forward validation
        if (Boolean.TRUE.equals(requestDto.getCarryForwardAllowed())) {
            if (requestDto.getMaxCarryForwardDays() == null || requestDto.getMaxCarryForwardDays() <= 0) {
                throw new InvalidParameterException(
                        ValidationMessage.MAX_CARRY_FORWARD_REQUIRED
                );
            }
            leavePolicy.setMaxCarryForwardDays(requestDto.getMaxCarryForwardDays());
        } else {
            leavePolicy.setMaxCarryForwardDays(0);
        }

        LeavePolicy savedPolicy = leavePolicyRepository.save(leavePolicy);

        return leavePolicyMapper.toResponseDto(savedPolicy);
    }


}
