package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;

public interface ComapanyService {
    CompanyResponseDto addCompany(CompanyRequestDto requestDto);
}
