package com.lms.LMS.config;

import com.lms.LMS.entities.*;
import com.lms.LMS.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CompanyRepository companyRepo;
    private final DepartmentRepository departmentRepo;
    private final DesignationRepository designationRepo;
    private final RoleRepository roleRepo;
    private final EmployeeRepository employeeRepo;

    @Override
    public void run(String... args) throws Exception {

        // Check if data already exists
        if (companyRepo.count() > 0) {
            System.out.println("Mock data already exists. Skipping...");
            return;
        }

        System.out.println("Loading mock data...");

        // 1️⃣ Insert Company
        Company comp = new Company();
        comp.setName("SGIC Pvt Ltd");
        comp.setEmail("info@sgic.com");
        comp.setAddress("Colombo, Sri Lanka");
        comp.setPhoneNumber(0771234567);
        companyRepo.save(comp);

        // 2️⃣ Insert Departments
        Department hr = new Department();
        hr.setName("HR Department");
        hr.setCompany(comp);

        Department it = new Department();
        it.setName("IT Department");
        it.setCompany(comp);

        departmentRepo.saveAll(List.of(hr, it));

        // 3️⃣ Insert Designations
        Designation hrManager = new Designation();
        hrManager.setName("HR Manager");
        hrManager.setDepartment(hr);

        Designation softwareEngineer = new Designation();
        softwareEngineer.setName("Software Engineer");
        softwareEngineer.setDepartment(it);

        designationRepo.saveAll(List.of(hrManager, softwareEngineer));

        // 4️⃣ Insert Roles
        Role adminRole = new Role();
        adminRole.setName("Admin");
        adminRole.setDesignation(hrManager);

        Role userRole = new Role();
        userRole.setName("User");
        userRole.setDesignation(softwareEngineer);

        roleRepo.saveAll(List.of(adminRole, userRole));

        // 5️⃣ Insert Employees
        Employee emp1 = new Employee();
        emp1.setFirstName("John");
        emp1.setLastName("Doe");
        emp1.setEmail("john@sgic.com");
        emp1.setPassword("password123"); // (add bcrypt later)
        emp1.setJoinDate(LocalDate.of(2024, 1, 1));
        emp1.setPreviousExperience(2);
        emp1.setCompany(comp);
        emp1.setDepartment(hr);
        emp1.setDesignation(hrManager);
        emp1.setRole(List.of(adminRole));

        Employee emp2 = new Employee();
        emp2.setFirstName("Riya");
        emp2.setLastName("Yatheentharan");
        emp2.setEmail("riya@sgic.com");
        emp2.setPassword("riya@123");
        emp2.setJoinDate(LocalDate.of(2023, 5, 10));
        emp2.setPreviousExperience(1);
        emp2.setCompany(comp);
        emp2.setDepartment(it);
        emp2.setDesignation(softwareEngineer);
        emp2.setRole(List.of(userRole));

        employeeRepo.saveAll(List.of(emp1, emp2));

        System.out.println("Mock data inserted successfully!");
    }
}
