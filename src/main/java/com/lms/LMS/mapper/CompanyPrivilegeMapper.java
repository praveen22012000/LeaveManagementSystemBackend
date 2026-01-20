package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.CompanyPrivilegeResponseDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Privilege;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = { PrivilegeMapper.class })
public interface CompanyPrivilegeMapper {

    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.name", target = "companyName")
    @Mapping(source = "privileges", target = "privileges")
    CompanyPrivilegeResponseDto toResponseDto(Company company, List<PrivilegeResponseDto> privileges);
}