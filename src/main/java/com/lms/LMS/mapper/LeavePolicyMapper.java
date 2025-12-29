package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.entities.LeavePolicy;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
//
@Mapper(componentModel = "spring", uses = { LeaveTypeMapper.class })
public interface LeavePolicyMapper {
    LeavePolicyResponseDto toResponseDto (LeavePolicy entity);
    LeavePolicy toEntity (LeavePolicyResponseDto dto);
}
