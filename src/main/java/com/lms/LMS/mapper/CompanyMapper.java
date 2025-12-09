package com.lms.LMS.mapper;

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
