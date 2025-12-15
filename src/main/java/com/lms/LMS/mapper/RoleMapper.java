package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.entities.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleResponseDto toResponseDto(Role role);
    RoleResponseDto toDto(Role role);


}