package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;
    private final LeaveTypeMapper leaveTypeMapper;

    // NORMALIZATION (IGNORE CASE + SPACES)
    private String normalizeLeaveType(String leaveType) {
        return leaveType
                .toLowerCase()
                .replaceAll("\\s+", "");
    }

    @Override
    public LeaveTypeResponseDto addLeaveType(LeaveTypeRequestDto requestDto) {
        String normalized = normalizeLeaveType(requestDto.getLeaveType());
        if (leaveTypeRepository.existsByNormalizedLeaveType(normalized)) {
            throw new AlreadyExistsException(
                    ValidationMessage.LEAVE_TYPE_ALREADY_EXISTS
            );
        }

        LeaveType leaveType = leaveTypeMapper.toEntity(requestDto);
        leaveType.setLeaveType(requestDto.getLeaveType().trim());
        leaveType.setNormalizedLeaveType(normalized);

        return leaveTypeMapper.toResponseDto(
                leaveTypeRepository.save(leaveType)
        );
    }

    @Override
    public void deleteLeaveType(Long id) {

        // Validate ID is positive
        if (id == null || id <= 0) {
            throw new InvalidParameterException(ValidationMessage.INVALID_ID);
        }

        // Check if leave type exists
        LeaveType leaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.LEAVE_TYPE_NOT_FOUND + id));

        // Optional: Check if this leave type is being used in leave requests
        // If you have a LeaveRequest entity that references LeaveType, add a check:
        // boolean inUse = leaveRequestRepository.existsByLeaveTypeId(id);
        // if (inUse) {
        //     throw new DataIntegrityViolationException("Cannot delete leave type as it is assigned to leave requests");
        // }

        leaveTypeRepository.delete(leaveType);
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
    public Page<LeaveTypeResponseDto> getAllLeaveTypes(int page, int size) {
        if(size <=0 && page <0){
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if(page<0){
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }

        PageRequest pageable = PageRequest.of(page, size);

        Page<LeaveTypeResponseDto> result=leaveTypeRepository.findAll(pageable)
                .map(LeaveType->
                        new LeaveTypeResponseDto(
                                LeaveType.getId(),
                                LeaveType.getLeaveType()
                        ));

        if(result.isEmpty()){
            throw new ResourceNotFoundException(ValidationMessage.NOT_FOUND);
        }
        return result;
    }

    @Override
    public LeaveTypeResponseDto updateLeaveType(Long id, LeaveTypeRequestDto dto) {
        // Validate request body
        if (dto == null || dto.getLeaveType() == null || dto.getLeaveType().isBlank()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }

        // Fetch existing leave type
        LeaveType existingLeaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ValidationMessage.LEAVE_TYPE_NOT_FOUND
                        ));

        // Normalize incoming value (IGNORE case + spaces)
        String normalizedIncoming = normalizeLeaveType(dto.getLeaveType());

        // If normalized value is DIFFERENT, check duplicates
        if (!normalizedIncoming.equals(existingLeaveType.getNormalizedLeaveType())
                && leaveTypeRepository.existsByNormalizedLeaveType(normalizedIncoming)) {

            throw new AlreadyExistsException(
                    ValidationMessage.LEAVE_TYPE_ALREADY_EXISTS
            );
        }

        // Update fields
        existingLeaveType.setLeaveType(dto.getLeaveType().trim());
        existingLeaveType.setNormalizedLeaveType(normalizedIncoming);

        // Save and return
        LeaveType updated = leaveTypeRepository.save(existingLeaveType);

        return leaveTypeMapper.toResponseDto(updated);
    }

}
