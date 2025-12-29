package com.lms.LMS.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveNotificationConfigRequestDto
{
    @NotNull(message = "Company ID is required")
    private Long companyId;

    @NotNull(message = "TO role ID is required")
    private Long toRoleId;

    @Valid
    private List<CcConfigByRoleRequestDto> ccConfigurations;
}
