package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.exceptionHandlers.*;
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
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_INDEX_MSG);
        }
        if (size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if (page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }
        PageRequest pageable = PageRequest.of(page, size);
        // Fetch data
        Page<CompanyResponseDto> companyPage =
                companyRepository.findAll(pageable)
                        .map(companyMapper::toDto);
        // No data
        if (companyPage.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FIND);}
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
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.COMPANY_NOT_FOUND + id));
        companyRepository.delete(company);
    }

    @Override
    public CompanyResponseDto addCompany(CompanyRequestDto companyRequestDto) {
        companyRepository.findByName(companyRequestDto.getName()).ifPresent(c -> {
            throw new AlreadyExistsException(ValidationMessage.COMPANY_EXIST);
        });
        if (companyRepository.existsByEmail(companyRequestDto.getEmail())) {
            throw new AlreadyExistsException(ValidationMessage.EMAIL_EXIST);
        }

        companyRepository.findByPhoneNumber(companyRequestDto.getPhoneNumber())
                .ifPresent(c -> {
                    throw new AlreadyExistsException(ValidationMessage.PHONE_NUMBER_EXIST);
                });

        if (companyRequestDto.getEmail() == null || companyRequestDto.getEmail().isBlank()) {
            throw new MissingFieldException(ValidationMessage.EMAIL_NOT_EMPTY);
        }

        if (!companyRequestDto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidParameterException(ValidationMessage.INVALID_EMAIL);
        }

        if (!companyRequestDto.getName().matches("[a-zA-Z]+")) {
            throw new MissingFieldException(ValidationMessage.COMPANY_NAME_INVALID);
        }

        Company entity = companyMapper.toEntity(companyRequestDto);
        Company savedCompany = companyRepository.save(entity);

        return companyMapper.toDto(savedCompany);

    }
}
