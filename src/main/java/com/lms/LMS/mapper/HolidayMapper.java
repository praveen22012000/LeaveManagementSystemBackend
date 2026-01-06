package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.entities.Holiday;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HolidayMapper {

    // company is ignored because it will be set from the logged-in admin
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Holiday toEntity(HolidayRequestDto dto);

    // Map company object to companyId field in response DTO
    @Mapping(source = "company.id", target = "companyId")
    HolidayResponseDto toDto(Holiday entity);

    List<HolidayResponseDto> toDtoList(List<Holiday> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(HolidayRequestDto dto, @MappingTarget Holiday entity);
}
