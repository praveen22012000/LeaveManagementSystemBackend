package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CcConfigForSingleRoleRequestDto
{
    @NotNull(message = "Company ID is required")
    private Long companyId;

    @NotNull(message = "TO role ID is required")
    private Long toRoleId; // The role selected as primary recipient (radio button in UI)

    @NotNull(message = "For role ID is required")
    private Long forRoleId; // The role selected in dropdown (who is requesting leave)

    @NotEmpty(message = "At least one CC role ID is required")
    private List<Long> ccRoleIds; // The roles checked in UI (who receives CC)
}
