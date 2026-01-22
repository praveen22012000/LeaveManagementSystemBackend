package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyPrivilegeResponseDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.CompanyPrivilege;
import com.lms.LMS.entities.Privilege;
import com.lms.LMS.mapper.CompanyPrivilegeMapper;
import com.lms.LMS.mapper.PrivilegeMapper;
import com.lms.LMS.repositories.CompanyPrivilegeRepository;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.PrivilegeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyPrivilegeServiceImpl implements CompanyPrivilegeService {

        private final CompanyPrivilegeRepository companyPrivilegeRepository;
        private final CompanyRepository companyRepository;
        private final PrivilegeRepository privilegeRepository;
        private final CompanyPrivilegeMapper companyPrivilegeMapper;
        private final PrivilegeMapper privilegeMapper;

        private final com.lms.LMS.repositories.EmployeeRepository employeeRepository;

        @Override
        @Transactional
        public void assignPrivilegesToCompany(Long companyId, List<String> privilegeCodes) {
                // Verify company exists
                Company company = companyRepository.findById(companyId)
                                .orElseThrow(() -> new RuntimeException("Company not found with id: " + companyId));

                // Process each privilege code
                for (String code : privilegeCodes) {
                        Privilege privilege = privilegeRepository.findByCode(code)
                                        .orElseThrow(() -> new RuntimeException(
                                                        "Privilege not found with code: " + code));

                        // Check if the company-privilege relationship already exists
                        companyPrivilegeRepository.findByCompanyIdAndPrivilegeId(companyId, privilege.getId())
                                        .ifPresentOrElse(
                                                        // If exists, activate it
                                                        cp -> {
                                                                if (!cp.getIsActive()) {
                                                                        cp.setIsActive(true);
                                                                        companyPrivilegeRepository.save(cp);
                                                                }
                                                        },
                                                        // If not exists, create new
                                                        () -> {
                                                                CompanyPrivilege companyPrivilege = new CompanyPrivilege();
                                                                companyPrivilege.setCompany(company);
                                                                companyPrivilege.setPrivilege(privilege);
                                                                companyPrivilege.setIsActive(true);
                                                                companyPrivilegeRepository.save(companyPrivilege);
                                                        });
                }
        }

        @Override
        public CompanyPrivilegeResponseDto getCompanyPrivileges(Long companyId) {
                // Verify company exists
                Company company = companyRepository.findById(companyId)
                                .orElseThrow(() -> new RuntimeException("Company not found with id: " + companyId));

                // Get all active privileges for the company
                List<CompanyPrivilege> companyPrivileges = companyPrivilegeRepository
                                .findByCompanyIdAndIsActive(companyId, true);

                // Extract privileges and convert to DTOs
                List<PrivilegeResponseDto> privileges = companyPrivileges.stream()
                                .map(cp -> privilegeMapper.toDto(cp.getPrivilege()))
                                .collect(Collectors.toList());

                return companyPrivilegeMapper.toResponseDto(company, privileges);
        }

        @Override
        @Transactional
        public void removePrivilegeFromCompany(Long companyId, String privilegeCode) {
                // Verify company exists
                companyRepository.findById(companyId)
                                .orElseThrow(() -> new RuntimeException("Company not found with id: " + companyId));

                // Find the company privilege and deactivate it
                CompanyPrivilege companyPrivilege = companyPrivilegeRepository
                                .findByCompanyIdAndPrivilegeCode(companyId, privilegeCode)
                                .orElseThrow(() -> new RuntimeException(
                                                "Privilege " + privilegeCode + " not assigned to company with id: "
                                                                + companyId));

                companyPrivilege.setIsActive(false);
                companyPrivilegeRepository.save(companyPrivilege);
        }

        @Override
        public boolean hasPrivilege(Long companyId, String privilegeCode) {
                return companyPrivilegeRepository
                                .findByCompanyIdAndPrivilegeCode(companyId, privilegeCode)
                                .map(CompanyPrivilege::getIsActive)
                                .orElse(false);
        }

        @Override
        public CompanyPrivilegeResponseDto getMyCompanyPrivileges() {
                // Get current user's email from security context
                String email = org.springframework.security.core.context.SecurityContextHolder.getContext()
                                .getAuthentication().getName();

                // Find employee by email
                com.lms.LMS.entities.Employee employee = employeeRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));

                if (employee.getCompany() == null) {
                        throw new RuntimeException("Employee is not assigned to any company");
                }

                return getCompanyPrivileges(employee.getCompany().getId());
        }

        @Override
        @Transactional
        public void assignAllPrivilegesToCompany(Long companyId) {
                // Verify company exists
                Company company = companyRepository.findById(companyId)
                                .orElseThrow(() -> new RuntimeException("Company not found with id: " + companyId));

                // Get all available privileges
                List<Privilege> allPrivileges = privilegeRepository.findAll();

                if (allPrivileges.isEmpty()) {
                        throw new RuntimeException("No privileges found in the system");
                }

                // Assign all privileges to the company
                for (Privilege privilege : allPrivileges) {
                        // Check if the company-privilege relationship already exists
                        companyPrivilegeRepository.findByCompanyIdAndPrivilegeId(companyId, privilege.getId())
                                        .ifPresentOrElse(
                                                        // If exists, activate it
                                                        cp -> {
                                                                if (!cp.getIsActive()) {
                                                                        cp.setIsActive(true);
                                                                        companyPrivilegeRepository.save(cp);
                                                                }
                                                        },
                                                        // If not exists, create new
                                                        () -> {
                                                                CompanyPrivilege companyPrivilege = new CompanyPrivilege();
                                                                companyPrivilege.setCompany(company);
                                                                companyPrivilege.setPrivilege(privilege);
                                                                companyPrivilege.setIsActive(true);
                                                                companyPrivilegeRepository.save(companyPrivilege);
                                                        });
                }
        }
}
