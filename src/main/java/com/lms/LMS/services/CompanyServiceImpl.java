//package com.lms.LMS.services;
//
//import com.lms.LMS.dto.response.CompanyResponseDto;
//import com.lms.LMS.mapper.CompanyMapper;
//import com.lms.LMS.repositories.CompanyRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class CompanyServiceImpl implements ComapanyService {
//
//    private final CompanyRepository companyRepository;
//    private final CompanyMapper companyMapper;
//
//    @Override
//    public Page<CompanyResponseDto> getAllCompanies(Pageable pageable) {
//        return companyRepository.findAll(pageable)
//                .map(companyMapper::toDto);
//    }
//}
package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.repositories.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements ComapanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Override
    public Page<CompanyResponseDto> getAllCompanies(int page, int size) {

        // Validate page and size
        if(page <0 & size <= 0) {
            throw new InvalidPageSizeException("Page number cannot be negative &Page size must be greater than 0");
        }
        if (size <= 0) {
            throw new InvalidPageSizeException("Page size must be greater than 0");
        }

        if (page < 0) {
            throw new InvalidPageSizeException("Page number cannot be negative");
        }

        PageRequest pageable = PageRequest.of(page, size);

        // Fetch data
        Page<CompanyResponseDto> companyPage =
                companyRepository.findAll(pageable)
                        .map(companyMapper::toDto);

        // No data
        if (companyPage.isEmpty()) {
            throw new ResourceNotFoundException("No Company data found");
        }

        return companyPage;
    }
}
