package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.WeeklyOffRequestDto;
import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.WeeklyOff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WeeklyOffMapper {

    @Mapping(target = "id", ignore =true)
    @Mapping(target = "company", source = "company")
    @Mapping(target = "dayOfWeek", ignore = true)
    @Mapping(target = "year", source = "dto.year")
    @Mapping(target = "isActive", constant = "true")
    WeeklyOff toEntity(WeeklyOffRequestDto dto, Company company);

    @Mapping(target = "companyId", source = "company.id")
    WeeklyOffResponseDto toResponse(WeeklyOff entity);
}
