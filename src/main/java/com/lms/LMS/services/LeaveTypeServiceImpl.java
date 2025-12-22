package com.lms.LMS.services.impl;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.mapper.LeaveTypeMapper;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.services.LeaveTypeService;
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
}
