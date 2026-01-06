package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeeklyOffResponseDto {

    private Long id;
    private Long companyId;
    private DayOfWeek dayOfWeek;
    private Boolean isActive;
    private Integer year;
}
