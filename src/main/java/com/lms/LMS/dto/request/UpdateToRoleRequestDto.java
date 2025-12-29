package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateToRoleRequestDto
{
    @NotNull(message = "Company ID is required")
    private Long companyId;

    @NotNull(message = "TO role ID is required")
    private Long toRoleId;
}
