package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    // Map Company entity to CompanyResponseDto
    CompanyResponseDto toResponseDto(Company company);
}
