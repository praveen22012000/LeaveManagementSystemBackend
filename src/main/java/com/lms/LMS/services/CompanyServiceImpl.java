package com.lms.LMS.services;

import com.lms.LMS.entities.Company;
import com.lms.LMS.exceptionHandlers.InvalidFieldException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.repositories.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.utils.ValidationMessage;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements ComapanyService{
    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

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
