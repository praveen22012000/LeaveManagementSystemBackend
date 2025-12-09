// CompanyService.java (corrected interface name from ComapanyService)
package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;

public interface ComapanyService {
    CompanyRequestDto updateCompanyDetails(CompanyRequestDto companyRequestDto, Long id);
}