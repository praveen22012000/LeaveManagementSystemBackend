package com.lms.LMS.services;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.LeaveTypeRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaveTypeServiceImpl implements LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;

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
}
