package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeaveTypeMapper;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;
    private final LeaveTypeMapper leaveTypeMapper;

    @Override
    public void deleteLeaveType(Long id) {

        // Validate ID is positive
        if (id == null || id <= 0) {
            throw new InvalidParameterException(ValidationMessage.INVALID_ID);
        }

        // Check if leave type exists
        LeaveType leaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.NOT_FOUND + id));

        // Optional: Check if this leave type is being used in leave requests
        // If you have a LeaveRequest entity that references LeaveType, add a check:
        // boolean inUse = leaveRequestRepository.existsByLeaveTypeId(id);
        // if (inUse) {
        //     throw new DataIntegrityViolationException("Cannot delete leave type as it is assigned to leave requests");
        // }

        leaveTypeRepository.delete(leaveType);
    }

    // ... other methods (create, update, getAll, getById) can be implemented similarly
}