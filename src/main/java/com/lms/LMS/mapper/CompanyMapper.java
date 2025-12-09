package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    // ---- Request DTO mappings ----
    CompanyRequestDto toRequestDto(Company entity);
    Company toEntity(CompanyRequestDto dto);
    List<CompanyRequestDto> toRequestDtoList(List<Company> entities);

    // ---- Response DTO mappings ----
    CompanyResponseDto toResponseDto(Company entity);
    List<CompanyResponseDto> toResponseDtoList(List<Company> entities);

    // ---- Update existing entity ----
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromDto(CompanyRequestDto dto, @MappingTarget Company entity);
}
