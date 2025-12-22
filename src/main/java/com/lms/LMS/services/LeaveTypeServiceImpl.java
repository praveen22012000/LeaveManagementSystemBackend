
package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeaveTypeMapper;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.ValidationMessage;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;
    private final LeaveTypeMapper leaveTypeMapper;

    @Override
    public LeaveTypeResponseDto addLeaveType(LeaveTypeRequestDto requestDto) {

        // Check duplicate leave type
        if (leaveTypeRepository.existsByLeaveType(requestDto.getLeaveType())) {
            throw new RuntimeException("Leave type already exists");
        }

        // Convert DTO → Entity
        LeaveType leaveType = leaveTypeMapper.toEntity(requestDto);

        // Save entity
        LeaveType savedLeaveType = leaveTypeRepository.save(leaveType);

        // Convert Entity → Response DTO
        return leaveTypeMapper.toResponseDto(savedLeaveType);
    }

    @Override
    public LeaveTypeResponseDto getLeaveTypeByid(Long id){

        LeaveType leaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_TYPE_NOT_FOUND
                        ));

        return leaveTypeMapper.toResponseDto(leaveType);
    }

    @Override
    public LeaveTypeResponseDto updateLeaveType(Long id, LeaveTypeRequestDto dto) {

        if (dto.getLeaveType() == null || dto.getLeaveType().isBlank()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }

        LeaveType leaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_TYPE_NOT_FOUND
                        ));

        String trimmedLeaveType = dto.getLeaveType().trim();

        if (!trimmedLeaveType.equalsIgnoreCase(leaveType.getLeaveType())
                && leaveTypeRepository.existsByLeaveType(trimmedLeaveType)) {
            throw new AlreadyExistsException(
                    ValidationMessage.LEAVE_TYPE_ALREADY_EXISTS
            );
        }

        leaveType.setLeaveType(trimmedLeaveType);

        LeaveType updatedLeaveType = leaveTypeRepository.save(leaveType);

        return leaveTypeMapper.toResponseDto(updatedLeaveType);
    }



}
