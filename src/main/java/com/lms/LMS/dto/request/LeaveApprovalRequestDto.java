package com.lms.LMS.dto.request;

import com.lms.LMS.enums.LeaveStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveApprovalRequestDto {
    @NotNull(message = "Leave Request ID is required")
    private Long leaveRequestId;

    @NotNull(message = "Status is required")
    private LeaveStatus status;

    private String reason;
}
