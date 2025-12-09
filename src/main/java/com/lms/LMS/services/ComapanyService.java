package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import org.springframework.data.domain.Page;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;

public interface ComapanyService {
    Page<CompanyResponseDto> getAllCompanies(int page, int size);
    CompanyResponseDto companyGetById(Long id);
    void deleteCompany(Long id);
    CompanyResponseDto addCompany(CompanyRequestDto requestDto);
}
