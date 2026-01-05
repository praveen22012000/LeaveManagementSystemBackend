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

    // Request DTO → Entity
    Holiday toEntity(HolidayRequestDto dto);

    // Entity → Response DTO
    @Mapping(source = "company.id", target = "companyId")
    HolidayResponseDto toResponseDto(Holiday entity);

    List<HolidayResponseDto> toResponseDtoList(List<Holiday> entities);

    // Update existing entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "company", ignore = true) // company never changes
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(HolidayRequestDto dto, @MappingTarget Holiday entity);
}
