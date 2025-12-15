package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.entities.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleResponseDto toResponseDto(Role role);

}
