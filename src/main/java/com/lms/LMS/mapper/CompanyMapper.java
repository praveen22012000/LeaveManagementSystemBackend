// Modified CompanyMapper.java (added mapping for phoneNumber if needed, but since names match, no change required)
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

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromDto(CompanyRequestDto companyDto, @MappingTarget Company company);
}