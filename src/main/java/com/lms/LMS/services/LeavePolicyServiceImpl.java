package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.LeavePolicyAlreadyExistsException;
import com.lms.LMS.exceptionHandlers.LeavePolicyAlreadyExistsException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeavePolicyMapper;
import com.lms.LMS.repositories.LeavePolicyRepository;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeavePolicyServiceImpl implements LeavePolicyService {
    private final LeavePolicyRepository leavePolicyRepository;
    private final LeaveTypeRepository leaveTypeRepository;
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
                        .map(leavePolicyMapper::toResponseDto);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException(
                    ValidationMessage.LEAVE_POLICY_NOT_FOUND_ANY
            );
        }

        return result;
    }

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

    @Override
    public LeavePolicyResponseDto addLeavePolicy(LeavePolicyRequestDto requestDto) {

        LeaveType leaveType = leaveTypeRepository
                .findById(requestDto.getLeaveTypeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_TYPE_NOT_FOUND
                        ));

        // /Check if leave policy already exists for this leave type
        leavePolicyRepository.findByLeaveTypeId(requestDto.getLeaveTypeId())
                .ifPresent(existingPolicy -> {
                    throw new LeavePolicyAlreadyExistsException(ValidationMessage.LEAVE_POLICY_ALREADY_EXIST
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
