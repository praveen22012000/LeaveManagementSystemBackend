package com.lms.LMS.services;

import com.lms.LMS.dto.request.CcConfigForSingleRoleRequestDto;
import com.lms.LMS.dto.request.LeaveNotificationConfigRequestDto;
import com.lms.LMS.dto.request.UpdateToRoleRequestDto;
import com.lms.LMS.dto.response.LeaveNotificationConfigResponseDto;
import com.lms.LMS.dto.response.LeaveRecipientsResponseDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface LeaveNotificationConfigService
{
    LeaveNotificationConfigResponseDto createOrUpdateConfig(LeaveNotificationConfigRequestDto dto);

    /**
     * Add or update CC configuration for a single role (matches UI flow)
     * This allows incremental configuration without overwriting other roles
     */
    LeaveNotificationConfigResponseDto addOrUpdateCcConfigForRole(CcConfigForSingleRoleRequestDto dto);

    /**
     * Updates only the TO recipient role for a company
     * Does not affect existing CC configurations
     */
    LeaveNotificationConfigResponseDto updateToRole(UpdateToRoleRequestDto dto);

    LeaveNotificationConfigResponseDto getConfigById(Long id);

    LeaveNotificationConfigResponseDto getConfigByCompany(Long companyId);

    Page<LeaveNotificationConfigResponseDto> getAllConfigs(int page, int size);

    void deleteConfig(Long id);

    LeaveRecipientsResponseDto getRecipientsByEmployee(String employeeEmail);

    public List<LeaveRequestResponseDto.EmployeeInfo> getToRecipientsByEmployee(String employeeEmail);

    List<String> getCcRecipientsByEmployee(String employeeEmail);
}