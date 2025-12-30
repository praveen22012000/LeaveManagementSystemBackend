package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.LeaveNotificationConfigResponseDto;
import com.lms.LMS.entities.LeaveNotificationConfig;
import com.lms.LMS.entities.LeaveNotificationConfigCc;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface LeaveNotificationConfigMapper
{
    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.name", target = "companyName")
    @Mapping(source = "toRole.id", target = "toRoleId")
    @Mapping(source = "toRole.name", target = "toRoleName")
    @Mapping(target = "ccConfigurations", expression = "java(mapCcConfigurations(entity.getCcRoles()))")
    LeaveNotificationConfigResponseDto toResponseDto(LeaveNotificationConfig entity);

    /**
     * Maps the flat list of CC configurations to a grouped structure by forRole
     * Example: [Staff->Admin, Staff->Manager, Manager->Admin] becomes:
     * {Staff: [Admin, Manager], Manager: [Admin]}
     */
    default List<LeaveNotificationConfigResponseDto.CcConfigByRoleDto> mapCcConfigurations(
            List<LeaveNotificationConfigCc> ccRoles) {
        if (ccRoles == null || ccRoles.isEmpty()) {
            return new ArrayList<>();
        }

        // Group CC configurations by forRole
        Map<Long, List<LeaveNotificationConfigCc>> groupedByRole = ccRoles.stream()
                .collect(Collectors.groupingBy(cc -> cc.getForRole().getId()));

        // Convert to DTO structure
        return groupedByRole.entrySet().stream()
                .map(entry -> {
                    Long forRoleId = entry.getKey();
                    List<LeaveNotificationConfigCc> ccs = entry.getValue();

                    // Get forRole name from the first entry (all have the same forRole)
                    String forRoleName = ccs.get(0).getForRole().getName();

                    // Map all CC roles for this forRole
                    List<LeaveNotificationConfigResponseDto.RoleDto> ccRoleDtos = ccs.stream()
                            .map(cc -> new LeaveNotificationConfigResponseDto.RoleDto(
                                    cc.getCcRole().getId(),
                                    cc.getCcRole().getName()))
                            .collect(Collectors.toList());

                    return new LeaveNotificationConfigResponseDto.CcConfigByRoleDto(
                            forRoleId, forRoleName, ccRoleDtos);
                })
                .collect(Collectors.toList());
    }
}
