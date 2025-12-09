package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.entities.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    CompanyRequestDto toDto(Company company);
    Company toEntity(CompanyRequestDto companyDto);

    List<CompanyRequestDto> toDtoList(List<Company> companyList);
    List<Company> toEntityList(List<CompanyRequestDto> companyDtoList);
import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    CompanyResponseDto toDto (Company entity);
    Company toEntity(CompanyResponseDto dto);
//    List<CompanyResponseDto> toDtoList(List<Company> entityList);
    List<Company> toEntityList(List<CompanyResponseDto> dtoList);

    // Map Company entity to CompanyResponseDto
    CompanyResponseDto toResponseDto(Company company);
    Company toEntity (CompanyRequestDto companyRequestDto);
}

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromDto(CompanyRequestDto companyDto, @MappingTarget Company company);
}