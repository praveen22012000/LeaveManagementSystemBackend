package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;

public interface ComapanyService {
    CompanyResponseDto companyGetById(Long id);
    void deleteCompany(Long id);
}