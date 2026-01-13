package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.entities.LeaveType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LeaveTypeMapper {

    // ---- Request DTO mappings ----
    LeaveTypeRequestDto toRequestDto(LeaveType entity);
    LeaveType toEntity(LeaveTypeRequestDto dto);
    List<LeaveTypeRequestDto> toRequestDtoList(List<LeaveType> entities);

    // ---- Response DTO mappings ----
    LeaveTypeResponseDto toResponseDto(LeaveType entity);
    List<LeaveTypeResponseDto> toResponseDtoList(List<LeaveType> entities);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "normalizedLeaveType", ignore = true)
    void updateFromDto(LeaveTypeRequestDto dto, @MappingTarget LeaveType entity);
}
