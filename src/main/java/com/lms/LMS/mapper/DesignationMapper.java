// Updated DesignationMapper.java
package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.DesignationRequestDto;
import com.lms.LMS.dto.response.DesignationResponseDto;
import com.lms.LMS.entities.Designation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DesignationMapper {

    @Mapping(target = "department", ignore = true)
    Designation toEntity(DesignationRequestDto dto);

    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    DesignationResponseDto toDto(Designation designation);
}