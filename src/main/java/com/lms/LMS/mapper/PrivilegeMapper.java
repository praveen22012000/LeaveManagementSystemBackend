package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.PrivilegeRequestDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;
import com.lms.LMS.entities.Privilege;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrivilegeMapper {
    Privilege toEntity(PrivilegeRequestDto dto);

    PrivilegeResponseDto toDto(Privilege entity);

    List<PrivilegeResponseDto> toDtoList(List<Privilege> entities);
}
