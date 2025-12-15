package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.DepartmentRequestDto;
import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.entities.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    Department toEntity(DepartmentRequestDto requestDto);

    @Mapping(source = "company.id", target = "company_id")
    DepartmentResponseDto toDto(Department department);
    }

