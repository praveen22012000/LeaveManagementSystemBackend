package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.entities.LeaveType;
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
    public LeavePolicyResponseDto updateLeavePolicy(Long id, LeavePolicyRequestDto requestDto) {

        LeavePolicy leavePolicy = leavePolicyRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() ->
                        new EntityNotFoundException(ValidationMessage.LEAVE_POLICY_NOT_FOUND)
                );

        LeaveType leaveType = leaveTypeRepository.findById(requestDto.getLeaveTypeId()).orElseThrow(() ->
                        new EntityNotFoundException("Leave type not found with id: " + requestDto.getLeaveTypeId())
                );

        leavePolicy.setLeaveType(leaveType);
        leavePolicy.setMinExperience(requestDto.getMinExperience());
        leavePolicy.setMaxExperience(requestDto.getMaxExperience());
        leavePolicy.setDaysAllowed(requestDto.getDaysAllowed());
        leavePolicy.setCarryForwardAllowed(requestDto.getCarryForwardAllowed());

        if (Boolean.TRUE.equals(requestDto.getCarryForwardAllowed())) {
            leavePolicy.setMaxCarryForwardDays(requestDto.getMaxCarryForwardDays());
        } else {
            leavePolicy.setMaxCarryForwardDays(0);
        }

        LeavePolicy updatedLeavePolicy = leavePolicyRepository.save(leavePolicy);
        return leavePolicyMapper.toResponseDto(updatedLeavePolicy);
    }
}
