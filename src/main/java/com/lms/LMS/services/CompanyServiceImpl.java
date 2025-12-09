package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.utils.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyServiceImpl implements ComapanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private CompanyMapper companyMapper;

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

