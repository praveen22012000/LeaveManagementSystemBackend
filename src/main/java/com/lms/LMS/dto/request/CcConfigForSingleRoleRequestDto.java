package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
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
    @NotNull(message = ValidationMessage.COMPANY_ID)
    private Long companyId;

    @NotNull(message = ValidationMessage.TO_ROLE_ID)
    private Long toRoleId; // The role selected as primary recipient (radio button in UI)

    @NotNull(message = ValidationMessage.FOR_ROLE_ID)
    private Long forRoleId; // The role selected in dropdown (who is requesting leave)

    @NotEmpty(message = ValidationMessage.CC_ROLE_ID)
    private List<Long> ccRoleIds; // The roles checked in UI (who receives CC)
}
