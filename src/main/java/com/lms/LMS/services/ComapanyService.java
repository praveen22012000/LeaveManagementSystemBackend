package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import org.springframework.data.domain.Page;

public interface ComapanyService {
    Page<CompanyResponseDto> getAllCompanies(int page, int size);
    CompanyResponseDto companyGetById(Long id);
    void deleteCompany(Long id);
}
