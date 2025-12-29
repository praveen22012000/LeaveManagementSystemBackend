package com.lms.LMS.dto.request;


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
    @NotNull(message = "For role ID is required")
    private Long forRoleId; // The role that, when taking leave, triggers this CC

    @NotEmpty(message = "At least one CC role ID is required")
    private List<Long> ccRoleIds; // The roles that will receive CC emails

}
