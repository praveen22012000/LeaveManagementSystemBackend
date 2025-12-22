package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LeaveTypeRequestDto {
    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    private String leaveType;
}
