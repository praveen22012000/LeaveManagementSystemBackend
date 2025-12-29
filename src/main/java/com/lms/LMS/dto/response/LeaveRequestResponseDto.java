package com.lms.LMS.dto.response;

import com.lms.LMS.enums.HalfDayType;
import com.lms.LMS.enums.LeaveStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequestResponseDto
{
    private Long id;
    private LeaveTypeInfo leaveType;
    private EmployeeInfo employee;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer leaveDuration;
    private String reason;
    private LeaveStatus status;
    private Boolean halfDay;
    private HalfDayType halfDayType;
    private EmployeeInfo toEmail;
    private List<EmployeeInfo> ccEmails;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class LeaveTypeInfo {
        private Long id;
        private String leaveType;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class EmployeeInfo {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
    }
}
