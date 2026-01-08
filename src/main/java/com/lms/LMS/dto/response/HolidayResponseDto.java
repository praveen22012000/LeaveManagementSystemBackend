package com.lms.LMS.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lms.LMS.enums.HalfDayType;
import com.lms.LMS.enums.HolidayType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HolidayResponseDto {
    private Long id;
    private String name;
    private LocalDate date;
    private HolidayType holidayType;
    private Long companyId;
}