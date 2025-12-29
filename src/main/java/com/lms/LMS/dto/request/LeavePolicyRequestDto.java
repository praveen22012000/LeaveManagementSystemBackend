package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeavePolicyRequestDto {

    @NotNull(message = ValidationMessage.LEAVE_TYPE_ID_REQUIRED)
    private Long leaveTypeId;

    @NotNull(message = ValidationMessage.MISMATCH_FIELD)
    @Min(value = 0, message = ValidationMessage.MIN_EXPERIENCE_N0_NEGATIVE)
    private Integer minExperience;

    @NotNull(message = ValidationMessage.MISMATCH_FIELD)
    @Min(value = 0, message = ValidationMessage.MAX_EXPERIENCE_N0_NEGATIVE)
    private Integer maxExperience;

    @NotNull(message = ValidationMessage.MISMATCH_FIELD)
    @Min(value = 1, message = ValidationMessage.INVALID_DAYS_ALLOWED)
    private Integer daysAllowed;

    @NotNull(message = ValidationMessage.MISMATCH_FIELD)
    private Boolean carryForwardAllowed;

    @Min(value = 0, message = ValidationMessage.MAX_CARRY_FORWARD_NO_NEGATIVE)
    private Integer maxCarryForwardDays;
}