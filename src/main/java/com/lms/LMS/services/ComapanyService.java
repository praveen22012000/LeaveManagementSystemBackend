package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//public interface ComapanyService {
//    Page<CompanyResponseDto> getAllCompanies(Pageable pageable);
//}
public interface ComapanyService {
    Page<CompanyResponseDto> getAllCompanies(int page, int size);
}
