package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeaveTypeMapper;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {
    private final LeaveTypeRepository leaveTypeRepository;
    private final LeaveTypeMapper leaveTypeMapper;

    @Override
    public LeaveTypeResponseDto getLeaveTypeByid(Long id){


        LeaveType leaveType=leaveTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.LEAVE_TYPE_NOT_FOUND));
        return leaveTypeMapper.toResponseDto(leaveType);

    }

}
