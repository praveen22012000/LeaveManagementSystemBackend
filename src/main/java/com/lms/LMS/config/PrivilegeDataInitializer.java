package com.lms.LMS.config;

import com.lms.LMS.entities.Privilege;
import com.lms.LMS.repositories.PrivilegeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Order(1) // Run first to ensure privileges exist before company privilege assignment
public class PrivilegeDataInitializer implements CommandLineRunner {

        private final PrivilegeRepository privilegeRepository;

        @Override
        public void run(String... args) throws Exception {
                List<Privilege> defaultPrivileges = new ArrayList<>();

                // Dashboard Privilege
                defaultPrivileges.add(createPrivilege(
                                "VIEW_DASHBOARD",
                                "View Dashboard",
                                "Allows users to view the dashboard",
                                "DASHBOARD"));

                // Leave Management Privileges
                defaultPrivileges.add(createPrivilege(
                                "APPLY_LEAVE",
                                "Apply Leave",
                                "Allows users to apply for leave",
                                "LEAVE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "VIEW_OWN_LEAVES",
                                "View Own leaves",
                                "Allows users to view their own leave requests",
                                "LEAVE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "APPROVE_LEAVES",
                                "Approve Leaves",
                                "Allows users to approve or reject leave requests",
                                "LEAVE_MANAGEMENT"));

//                defaultPrivileges.add(createPrivilege(
//                                "VIEW_TEAM_LEAVES",
//                                "View Team Leaves",
//                                "Allows users to view team members' leave requests",
//                                "LEAVE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_LEAVE_TYPES",
                                "Manage Leave Types",
                                "Allows users to create and manage leave types",
                                "LEAVE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_LEAVE_POLICIES",
                                "Manage Leave policies",
                                "Allows users to create and manage leave policies",
                                "LEAVE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_LEAVE_ALLOCATION",
                                "Manage Leave Allocation",
                                "Allows users to manage leave allocation for employees",
                                "LEAVE_MANAGEMENT"));

                // Employee Management Privileges
                defaultPrivileges.add(createPrivilege(
                                "MANAGE_EMPLOYEES",
                                "Manage Employees",
                                "Allows users to manage employee records",
                                "EMPLOYEE_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_DESIGNATION",
                                "Manage Designation",
                                "Allows users to manage employee designations",
                                "EMPLOYEE_MANAGEMENT"));

                // Organizational Management Privileges
                defaultPrivileges.add(createPrivilege(
                                "MANAGE_DEPARTMENTS",
                                "Manage Departments",
                                "Allows users to manage department information",
                                "ORGANIZATIONAL_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_ROLES",
                                "Manage Roles",
                                "Allows users to manage roles and permissions",
                                "ORGANIZATIONAL_MANAGEMENT"));

                // NEW: Security and Privilege Management
                defaultPrivileges.add(createPrivilege(
                                "MANAGE_COMPANY_PRIVILEGES",
                                "Manage Company Privileges",
                                "Allows users to assign privileges to companies",
                                "SYSTEM_SETTINGS"));

//                defaultPrivileges.add(createPrivilege(
//                                "MANAGE_ROLE_PRIVILEGES",
//                                "Manage Role Privileges",
//                                "Allows users to assign privileges to roles",
//                                "ORGANIZATIONAL_MANAGEMENT"));

                // Report Privileges
                defaultPrivileges.add(createPrivilege(
                                "VIEW_REPORTS",
                                "View Reports",
                                "Allows users to view leave and employee reports",
                                "REPORTS"));

                // Configuration Privileges
                defaultPrivileges.add(createPrivilege(
                                "MANAGE_EMAIL_CONFIGURATION",
                                "Manage Email Configuration",
                                "Allows users to manage email settings and configurations",
                                "CONFIGURATION"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_LEAVE_NOTIFICATION_RULES",
                                "Manage Leave Notification rules",
                                "Allows users to manage leave notification rules",
                                "CONFIGURATION"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_HOLIDAY_CONFIGURATION",
                                "Manage Holiday Configuration",
                                "Allows users to manage holiday configurations",
                                "CONFIGURATION"));

                defaultPrivileges.add(createPrivilege(
                                "MANAGE_COMPANY",
                                "Manage Company",
                                "Allows users to manage company details",
                                "ORGANIZATIONAL_MANAGEMENT"));

                defaultPrivileges.add(createPrivilege(
                                "COMPANY_PRIVILEGE",
                                "company privilege configuration",
                                "Allows users to manage company configurations",
                                "CONFIGURATION"));

                defaultPrivileges.add(createPrivilege(
                                "ROLE_PRIVILEGE",
                                "role privilege configuration",
                                "Allows users to manage role configurations",
                                "CONFIGURATION"));

                // Upsert logic: Check if exists, if not create
                for (Privilege privilege : defaultPrivileges) {
                        if (privilegeRepository.findByCode(privilege.getCode()).isEmpty()) {
                                privilegeRepository.save(privilege);
                                System.out.println(" Helper: Created privilege " + privilege.getCode());
                        }
                }
        }

        private Privilege createPrivilege(String code, String name, String description, String category) {
                Privilege privilege = new Privilege();
                privilege.setCode(code);
                privilege.setName(name);
                privilege.setDescription(description);
                privilege.setCategory(category);
                return privilege;
        }
}
