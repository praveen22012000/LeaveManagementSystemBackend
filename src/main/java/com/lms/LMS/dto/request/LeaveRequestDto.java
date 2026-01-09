package com.lms.LMS.dto.request;

import com.lms.LMS.enums.HalfDayType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequestDto {
    @NotNull(message = "Leave type ID is required")
    private Long leaveTypeId;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotBlank(message = "Reason is required")
    private String reason;

    @NotNull(message = "Half day field is required")
    private Boolean halfDay;

    private HalfDayType halfDayType;

    // @NotNull(message = "To email employee ID is required") - Removed to allow
    // updates without this field
    private Long toEmailEmployeeId;

    // @NotEmpty(message = "At least one CC email employee ID is required") -
    // Removed to allow updates without this field
    private List<Long> ccEmailEmployeeIds;
}