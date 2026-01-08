package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import org.springframework.data.domain.Page;

public interface CompanyService {

    CompanyResponseDto updateCompanyDetails(CompanyRequestDto companyRequestDto, Long id);

    Page<CompanyResponseDto> getAllCompanies(int page, int size);

    CompanyResponseDto companyGetById(Long id);

    void deleteCompany(Long id);

    CompanyResponseDto addCompany(CompanyRequestDto requestDto);

    CompanyResponseDto getCompanyByEmployeeId(Long employeeId);

    CompanyResponseDto getCompanyOfLoggedInEmployee();

}
