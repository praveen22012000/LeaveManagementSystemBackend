package com.lms.LMS.services;

import com.lms.LMS.dto.request.CcConfigForSingleRoleRequestDto;
import com.lms.LMS.dto.request.LeaveNotificationConfigRequestDto;
import com.lms.LMS.dto.request.UpdateToRoleRequestDto;
import com.lms.LMS.dto.response.LeaveNotificationConfigResponseDto;
import com.lms.LMS.dto.response.LeaveRecipientsResponseDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.*;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.LeaveNotificationConfigMapper;
import com.lms.LMS.repositories.*;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class  LeaveNotificationConfigServiceImpl implements LeaveNotificationConfigService {
    private final LeaveNotificationConfigRepository configRepository;
    private final LeaveNotificationConfigCcRepository ccRepository;
    private final CompanyRepository companyRepository;
    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveNotificationConfigMapper mapper;

    @Override
    @Transactional
    public LeaveNotificationConfigResponseDto createOrUpdateConfig(LeaveNotificationConfigRequestDto dto) {
        // Validate company exists
        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        // Validate TO role exists
        Role toRole = roleRepository.findById(dto.getToRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("TO role not found"));

        // Validate all forRoles and ccRoles exist
        for (var ccConfig : dto.getCcConfigurations()) {
            // Validate forRole exists
            roleRepository.findById(ccConfig.getForRoleId())
                    .orElseThrow(() -> new ResourceNotFoundException("For role not found: " + ccConfig.getForRoleId()));

            // Validate all CC roles exist
            for (Long ccRoleId : ccConfig.getCcRoleIds()) {
                roleRepository.findById(ccRoleId)
                        .orElseThrow(() -> new ResourceNotFoundException("CC role not found: " + ccRoleId));
            }
        }

        // Check if config already exists for this company
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(dto.getCompanyId())
                .orElse(new LeaveNotificationConfig());

        // If updating existing config, clear the existing CC collection and delete from
        // DB
        if (config.getId() != null) {
            // Clear the collection to prevent orphan removal issues
            config.getCcRoles().clear();
            configRepository.flush();

            // Delete all existing CC configs for this config
            ccRepository.deleteByConfigId(config.getId());
            ccRepository.flush();
        }

        // Set main config fields
        config.setCompany(company);
        config.setToRole(toRole);
        config.setIsActive(true);

        // Save main config first
        LeaveNotificationConfig savedConfig = configRepository.save(config);

        // Create CC role entries based on role-based configurations
        List<LeaveNotificationConfigCc> ccRoles = new ArrayList<>();
        for (var ccConfig : dto.getCcConfigurations()) {
            Role forRole = roleRepository.findById(ccConfig.getForRoleId()).get();

            for (Long ccRoleId : ccConfig.getCcRoleIds()) {
                Role ccRole = roleRepository.findById(ccRoleId).get();

                LeaveNotificationConfigCc cc = new LeaveNotificationConfigCc();
                cc.setConfig(savedConfig);
                cc.setForRole(forRole);
                cc.setCcRole(ccRole);
                ccRoles.add(cc);
            }
        }

        // Save all new CC configs
        ccRepository.saveAll(ccRoles);

        // Refresh the config to get the updated CC collection from database
        savedConfig = configRepository.findById(savedConfig.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOTIFICATION_CONFIG_NOT_FOUND));

        return mapper.toResponseDto(savedConfig);
    }

    @Override
    @Transactional
    public LeaveNotificationConfigResponseDto addOrUpdateCcConfigForRole(CcConfigForSingleRoleRequestDto dto) {
        // Validate company exists
        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        // Validate TO role exists
        Role toRole = roleRepository.findById(dto.getToRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("TO role not found: " + dto.getToRoleId()));

        // Validate forRole exists
        Role forRole = roleRepository.findById(dto.getForRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("For role not found: " + dto.getForRoleId()));

        // Validate all CC roles exist
        List<Role> ccRolesList = new ArrayList<>();
        for (Long ccRoleId : dto.getCcRoleIds()) {
            Role ccRole = roleRepository.findById(ccRoleId)
                    .orElseThrow(() -> new ResourceNotFoundException("CC role not found: " + ccRoleId));
            ccRolesList.add(ccRole);
        }

        // Get or create main config for this company
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(dto.getCompanyId())
                .orElse(new LeaveNotificationConfig());

        // Set/Update company, TO role, and active status (happens every time)
        config.setCompany(company);
        config.setToRole(toRole);
        config.setIsActive(true);

        // Save main config first (creates if new, updates if existing)
        LeaveNotificationConfig savedConfig = configRepository.save(config);

        // Delete existing CC configurations for this specific forRole (incremental
        // update)
        List<LeaveNotificationConfigCc> existingConfigs = ccRepository
                .findByConfigIdAndForRoleId(savedConfig.getId(), dto.getForRoleId());

        if (!existingConfigs.isEmpty()) {
            ccRepository.deleteAll(existingConfigs);
        }

        // Create new CC role entries for this forRole
        List<LeaveNotificationConfigCc> newCcRoles = new ArrayList<>();
        for (Role ccRole : ccRolesList) {
            LeaveNotificationConfigCc cc = new LeaveNotificationConfigCc();
            cc.setConfig(savedConfig);
            cc.setForRole(forRole);
            cc.setCcRole(ccRole);
            newCcRoles.add(cc);
        }

        ccRepository.saveAll(newCcRoles);

        // Reload the full configuration to return complete data
        LeaveNotificationConfig updatedConfig = configRepository
                .findByIdAndIsActiveTrue(savedConfig.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOTIFICATION_CONFIG_NOT_FOUND));

        return mapper.toResponseDto(updatedConfig);
    }

    @Override
    @Transactional
    public LeaveNotificationConfigResponseDto updateToRole(UpdateToRoleRequestDto dto) {
        // Validate company exists
        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND));

        // Validate TO role exists
        Role toRole = roleRepository.findById(dto.getToRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("TO role not found: " + dto.getToRoleId()));

        // Get or create main config
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(dto.getCompanyId())
                .orElse(new LeaveNotificationConfig());

        // Update company and TO role without touching CCs
        config.setCompany(company);
        config.setToRole(toRole);
        config.setIsActive(true);

        LeaveNotificationConfig savedConfig = configRepository.save(config);

        return mapper.toResponseDto(savedConfig);
    }

    @Override
    public LeaveNotificationConfigResponseDto getConfigById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidParameterException(ValidationMessage.INVALID_ID);
        }

        LeaveNotificationConfig config = configRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOTIFICATION_CONFIG_NOT_FOUND));

        return mapper.toResponseDto(config);
    }

    @Override
    public LeaveNotificationConfigResponseDto getConfigByCompany(Long companyId) {
        if (companyId == null || companyId <= 0) {
            throw new InvalidParameterException(ValidationMessage.INVALID_ID);
        }

        // Verify company exists
        if (!companyRepository.existsById(companyId)) {
            throw new ResourceNotFoundException(ValidationMessage.COMPANY_NOT_FOUND);
        }

        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

        return mapper.toResponseDto(config);
    }

    @Override
    public Page<LeaveNotificationConfigResponseDto> getAllConfigs(int page, int size) {
        validatePagination(page, size);

        PageRequest pageable = PageRequest.of(page, size);
        Page<LeaveNotificationConfig> configPage = configRepository.findByIsActiveTrue(pageable);

        if (configPage.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.NOT_FOUND);
        }

        return configPage.map(mapper::toResponseDto);
    }

    @Override
    @Transactional
    public void deleteConfig(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidParameterException(ValidationMessage.INVALID_ID);
        }

        LeaveNotificationConfig config = configRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOTIFICATION_CONFIG_NOT_FOUND));

        // Soft delete
        config.setIsActive(false);
        configRepository.save(config);
    }

    @Override
    public LeaveRecipientsResponseDto getRecipientsByEmployee(String employeeEmail) {
        // Get employee by email
        Employee employee = employeeRepository.findByEmail(employeeEmail)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

        // Get employee's company ID and roles
        Long companyId = employee.getCompany().getId();
        List<Role> employeeRoles = employee.getRole();

        if (employeeRoles == null || employeeRoles.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Employee has no roles assigned: " + employeeEmail);
        }

        // Get notification configuration for this company
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

        // Find employees with the TO role in this company
        String toRoleName = config.getToRole().getName();
        List<Employee> toEmployees = employeeRepository
                .findByRoleNameAndCompanyId(toRoleName, companyId);

        if (toEmployees.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employee found with " + toRoleName + " role in this company");
        }

        // Get the first TO employee's email (you can modify logic if multiple exist)
        String toEmail = toEmployees.get(0).getEmail();

        // Find CC configurations for any of the employee's roles
        List<LeaveNotificationConfigCc> ccConfigs = new ArrayList<>();
        for (Role role : employeeRoles) {
            List<LeaveNotificationConfigCc> configs = ccRepository
                    .findByConfigIdAndForRoleId(config.getId(), role.getId());
            ccConfigs.addAll(configs);
        }

        if (ccConfigs.isEmpty()) {
            String roleNames = employeeRoles.stream()
                    .map(Role::getName)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Unknown");
            throw new ResourceNotFoundException(
                    "No CC configuration found for roles: " + roleNames);
        }

        // Find employees with CC roles in this company
        List<String> ccEmails = new ArrayList<>();
        for (LeaveNotificationConfigCc ccConfig : ccConfigs) {
            String ccRoleName = ccConfig.getCcRole().getName();
            List<Employee> ccEmployees = employeeRepository
                    .findByRoleNameAndCompanyId(ccRoleName, companyId);

            // Add all emails from employees with this role
            ccEmployees.forEach(emp -> ccEmails.add(emp.getEmail()));
        }

        if (ccEmails.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found with configured CC roles in this company");
        }

        return new LeaveRecipientsResponseDto(toEmail, ccEmails);
    }

    @Override
    public List<LeaveRequestResponseDto.EmployeeInfo> getToRecipientsByEmployee(String employeeEmail) {

        // Get employee by email
        Employee employee = employeeRepository.findByEmail(employeeEmail)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

        // Get employee's company ID
        Long companyId = employee.getCompany().getId();

        // Get notification configuration for this company
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

        // Find employees with the TO role in this company
        String toRoleName = config.getToRole().getName();
        List<Employee> toEmployees = employeeRepository
                .findByRoleNameAndCompanyId(toRoleName, companyId);

        if (toEmployees.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employee found with " + toRoleName + " role in this company");
        }

        // Return ALL TO employees as EmployeeInfo list
        return toEmployees.stream()
                .map(emp -> new LeaveRequestResponseDto.EmployeeInfo(
                        emp.getId(),
                        emp.getFirstName(),
                        emp.getLastName(),
                        emp.getEmail()
                ))
                .toList();
    }


    @Override
    public List<String> getCcRecipientsByEmployee(String employeeEmail) {
        // Get employee by email
        Employee employee = employeeRepository.findByEmail(employeeEmail)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.EMPLOYEE_ID_NOT_FOUND));

        // Get employee's company ID and roles
        Long companyId = employee.getCompany().getId();
        List<Role> employeeRoles = employee.getRole();

        if (employeeRoles == null || employeeRoles.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Employee has no roles assigned: " + employeeEmail);
        }

        // Get notification configuration for this company
        LeaveNotificationConfig config = configRepository
                .findByCompanyIdAndIsActiveTrue(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.NOTIFICATION_CONFIG_NOT_CONFIGURED));

        // Find CC configurations for any of the employee's roles
        List<LeaveNotificationConfigCc> ccConfigs = new ArrayList<>();
        for (Role role : employeeRoles) {
            List<LeaveNotificationConfigCc> configs = ccRepository
                    .findByConfigIdAndForRoleId(config.getId(), role.getId());
            ccConfigs.addAll(configs);
        }

        if (ccConfigs.isEmpty()) {
            String roleNames = employeeRoles.stream()
                    .map(Role::getName)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Unknown");
            throw new ResourceNotFoundException(
                    "No CC configuration found for roles: " + roleNames);
        }

        // Find employees with CC roles in this company
        List<String> ccEmails = new ArrayList<>();
        for (LeaveNotificationConfigCc ccConfig : ccConfigs) {
            String ccRoleName = ccConfig.getCcRole().getName();
            List<Employee> ccEmployees = employeeRepository
                    .findByRoleNameAndCompanyId(ccRoleName, companyId);

            // Add all emails from employees with this role
            ccEmployees.forEach(emp -> ccEmails.add(emp.getEmail()));
        }

        if (ccEmails.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found with configured CC roles in this company");
        }

        return ccEmails;
    }

    // Helper methods

    private void validatePagination(int page, int size) {
        if (size <= 0 && page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if (page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }
        if (size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
    }
}