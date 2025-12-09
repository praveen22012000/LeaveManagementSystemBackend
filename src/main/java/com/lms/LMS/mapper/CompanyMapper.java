package com.lms.LMS.mapper;


import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    Company toEntity (CompanyRequestDto companyRequestDto);
    CompanyResponseDto toDto (Company company);
}
