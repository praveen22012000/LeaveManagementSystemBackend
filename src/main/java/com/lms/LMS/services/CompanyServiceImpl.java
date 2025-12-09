// Modified CompanyServiceImpl.java
package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements ComapanyService {

    private final CompanyMapper companyMapper;
    private final CompanyRepository companyRepository;

    @Override
    public CompanyRequestDto updateCompanyDetails(CompanyRequestDto companyRequestDto, Long id) {
        // Check if company exists
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.NOT_FOUND));

        // Check for duplicate name (excluding current company)
        if (companyRequestDto.getName() != null &&
                !existingCompany.getName().equals(companyRequestDto.getName()) &&
                companyRepository.existsByNameAndIdNot(companyRequestDto.getName(), id)) {
            throw new AlreadyExistsException(ValidationMessage.DUPLICATE_ENTRY + ": Company with name '" + companyRequestDto.getName() + "' already exists");
        }

        // Check for duplicate email (excluding current company)
        if (companyRequestDto.getEmail() != null &&
                !existingCompany.getEmail().equals(companyRequestDto.getEmail()) &&
                companyRepository.existsByEmailAndIdNot(companyRequestDto.getEmail(), id)) {
            throw new AlreadyExistsException(ValidationMessage.DUPLICATE_ENTRY + ": Company with email '" + companyRequestDto.getEmail() + "' already exists");
        }

        // Check for duplicate phone number (excluding current company)
        if (companyRequestDto.getPhoneNumber() != null &&
                !existingCompany.getPhoneNumber().equals(companyRequestDto.getPhoneNumber()) &&
                companyRepository.existsByPhoneNumberAndIdNot(companyRequestDto.getPhoneNumber(), id)) {
            throw new AlreadyExistsException(ValidationMessage.DUPLICATE_ENTRY + ": Company with phone number '" + companyRequestDto.getPhoneNumber() + "' already exists");
        }

        // Update the company
        companyMapper.updateFromDto(companyRequestDto, existingCompany);
        Company updatedCompany = companyRepository.save(existingCompany);
        return companyMapper.toDto(updatedCompany);
    }
}