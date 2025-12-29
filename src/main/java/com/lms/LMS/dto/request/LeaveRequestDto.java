package com.lms.LMS.dto.request;

import com.lms.LMS.enums.HalfDayType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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

    @NotBlank(message = "To email is required")
    @Email(message = "Invalid email format")
    private String toEmail;

    @NotEmpty(message = "At least one CC email is required")
    private List<@Email(message = "Invalid email format") String> ccEmails;
}