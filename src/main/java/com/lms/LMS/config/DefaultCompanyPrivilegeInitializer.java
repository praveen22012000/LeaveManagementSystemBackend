package com.lms.LMS.config;

import com.lms.LMS.entities.Company;
import com.lms.LMS.repositories.CompanyPrivilegeRepository;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.services.CompanyPrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Order(2) // Run after PrivilegeDataInitializer to ensure privileges exist first
public class DefaultCompanyPrivilegeInitializer implements CommandLineRunner {

    private final CompanyRepository companyRepository;
    private final CompanyPrivilegeRepository companyPrivilegeRepository;
    private final CompanyPrivilegeService companyPrivilegeService;

    @Override
    public void run(String... args) throws Exception {
        // Find all companies
        List<Company> allCompanies = companyRepository.findAll();

        if (allCompanies.isEmpty()) {
            System.out.println(" No companies found in the database");
            return;
        }

        System.out.println(" Checking companies for privilege assignment...");

        // For each company, check if it has any privileges assigned
        for (Company company : allCompanies) {
            // Count the number of privileges assigned to this company
            long privilegeCount = companyPrivilegeRepository.findByCompanyIdAndIsActive(company.getId(), true).size();

            if (privilegeCount == 0) {
                try {
                    System.out.println(" Assigning default privileges to company: " + company.getName() + " (ID: "
                            + company.getId() + ")");
                    companyPrivilegeService.assignAllPrivilegesToCompany(company.getId());
                    System.out.println(" Successfully assigned all privileges to company: " + company.getName());
                } catch (Exception e) {
                    System.err.println(
                            " Failed to assign privileges to company " + company.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(" Company " + company.getName() + " already has " + privilegeCount
                        + " privilege(s) assigned");
            }
        }

        System.out.println(" Default company privilege initialization completed");
    }
}
