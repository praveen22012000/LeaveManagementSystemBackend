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

    Holiday toEntity(HolidayRequestDto dto);


    @Mapping(source = "company.id", target = "companyId")
    HolidayResponseDto toDto(Holiday entity);

    List<HolidayResponseDto> toDtoList(List<Holiday> entities);


}