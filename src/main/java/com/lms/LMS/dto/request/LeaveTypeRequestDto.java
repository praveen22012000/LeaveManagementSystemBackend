package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LeaveTypeRequestDto {

    @NotBlank(message = ValidationMessage.MISSING_PARAMETER)
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Leave type must contain only letters"
    )
    private String leaveType;
}
