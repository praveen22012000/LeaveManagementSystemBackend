package com.lms.LMS.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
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
    private String type;
    private Long companyId;
}
