package com.lms.LMS.services;

import com.lms.LMS.dto.request.CompanyRequestDto;
import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.exceptionHandlers.*;
import com.lms.LMS.mapper.CompanyMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;
    private final EmployeeRepository employeeRepository;
    private final CompanyPrivilegeService companyPrivilegeService;

    // -------------------- Add Company --------------------
    @Override
    public CompanyResponseDto addCompany(CompanyRequestDto companyRequestDto) {

        companyRepository.findByName(companyRequestDto.getName())
                .ifPresent(c -> {
                    throw new AlreadyExistsException(ValidationMessage.COMPANY_EXIST);
                });

        if (companyRepository.existsByEmail(companyRequestDto.getEmail())) {
            throw new AlreadyExistsException(ValidationMessage.EMAIL_EXIST);
        }

        companyRepository.findByPhoneNumber(companyRequestDto.getPhoneNumber())
                .ifPresent(c -> {
                    throw new AlreadyExistsException(ValidationMessage.PHONE_NUMBER_EXIST);
                });

        // validation
        String email = companyRequestDto.getEmail();
        if (email == null || email.isBlank()) {
            throw new MissingFieldException(ValidationMessage.EMAIL_NOT_EMPTY);
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new InvalidParameterException(ValidationMessage.INVALID_EMAIL);
        }

        if (companyRequestDto.getName() == null || !companyRequestDto.getName().matches("[a-zA-Z\\s]+")) {
            throw new InvalidParameterException(ValidationMessage.COMPANY_NAME_INVALID);
        }

        Company entity = companyMapper.toEntity(companyRequestDto);
        Company saved = companyRepository.save(entity);

        // Auto-assign all privileges to the newly created company
        try {
            companyPrivilegeService.assignAllPrivilegesToCompany(saved.getId());
        } catch (Exception e) {
            // Log the error but don't fail company creation
            System.err.println(
                    "Warning: Failed to auto-assign privileges to company " + saved.getId() + ": " + e.getMessage());
        }

        return companyMapper.toResponseDto(saved);
    }

    // -------------------- Update Company --------------------
    @Override
    public CompanyResponseDto updateCompanyDetails(CompanyRequestDto dto, Long id) {

        Company existing = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.NOT_FOUND));

        // check duplicate name
        if (dto.getName() != null &&
                !dto.getName().equals(existing.getName()) &&
                companyRepository.existsByNameAndIdNot(dto.getName(), id)) {
            throw new AlreadyExistsException("Company name already exists: " + dto.getName());
        }

        // check duplicate email
        if (dto.getEmail() != null &&
                !dto.getEmail().equals(existing.getEmail()) &&
                companyRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new AlreadyExistsException("Email already exists: " + dto.getEmail());
        }

        // check duplicate phone
        if (dto.getPhoneNumber() != null &&
                !dto.getPhoneNumber().equals(existing.getPhoneNumber()) &&
                companyRepository.existsByPhoneNumberAndIdNot(dto.getPhoneNumber(), id)) {
            throw new AlreadyExistsException("Phone number already exists: " + dto.getPhoneNumber());
        }

        // update values using MapStruct
        companyMapper.updateFromDto(dto, existing);

        Company updated = companyRepository.save(existing);
        return companyMapper.toResponseDto(updated);
    }

    // -------------------- Get All --------------------
    @Override
    public Page<CompanyResponseDto> getAllCompanies(int page, int size) {
        if (size <= 0 & page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_AND_SIZE);
        }
        if (size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if (page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }

        PageRequest pageable = PageRequest.of(page, size);

        Page<CompanyResponseDto> result = companyRepository.findAll(pageable)
                .map(companyMapper::toResponseDto);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FIND);
        }

        return result;
    }

    // -------------------- Get by ID --------------------
    @Override
    public CompanyResponseDto companyGetById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.COMPANY_NOT_FOUND + id));

        return companyMapper.toResponseDto(company);
    }

    // -------------------- Delete --------------------
    @Override
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(ValidationMessage.COMPANY_NOT_FOUND + id));

        companyRepository.delete(company);
    }

    @Override
    public CompanyResponseDto getCompanyByEmployeeId(Long employeeId) {
        // Fetch company using employee ID
        Company company = companyRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found for employee id: " + employeeId));

        return companyMapper.toResponseDto(company);
    }

    @Override
    public CompanyResponseDto getCompanyOfLoggedInEmployee() {

        // Get logged-in employee email
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        // Fetch employee
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + email));

        // Fetch employee's company
        Company company = employee.getCompany(); // because Employee has @ManyToOne Company

        if (company == null) {
            throw new ResourceNotFoundException("No company assigned to employee: " + email);
        }

        return companyMapper.toResponseDto(company);
    }

}
