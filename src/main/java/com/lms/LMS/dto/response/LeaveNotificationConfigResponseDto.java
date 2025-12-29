package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveNotificationConfigResponseDto
{
    // Response DTO for Leave Notification Configuration

    private Long id;
    private Long companyId;
    private String companyName;
    private Long toRoleId;
    private String toRoleName;
    private List<CcConfigByRoleDto> ccConfigurations;
    private Boolean isActive;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CcConfigByRoleDto {
        private Long forRoleId;
        private String forRoleName;
        private List<RoleDto> ccRoles;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RoleDto {
        private Long id;
        private String name;
    }
}
