package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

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

    @Override
    public CompanyResponseDto companyGetById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.COMPANY_NOT_FOUND + id));
        return companyMapper.toResponseDto(company);
    }

    @Override
    public void deleteCompany(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidParameterException("Invalid company id");
        }
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Company Id Not Found"));
        companyRepository.delete(company);
    }
}
