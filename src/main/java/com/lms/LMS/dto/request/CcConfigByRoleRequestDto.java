package com.lms.LMS.dto.request;


import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CcConfigByRoleRequestDto
{
    @NotNull(message = ValidationMessage.FOR_ROLE)
    private Long forRoleId;

    @NotEmpty(message = ValidationMessage.CC_ROLE)
    private List<Long> ccRoleIds;

}
