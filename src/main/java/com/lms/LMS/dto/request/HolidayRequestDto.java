package com.lms.LMS.dto.request;

import com.lms.LMS.enums.HalfDayType;
import com.lms.LMS.enums.HolidayType;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class HolidayRequestDto {

    @NotBlank(message = ValidationMessage.HOLIDAY_NAME)
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = ValidationMessage.HOLIDAY_NAME_INVALID
    )
    private String name;

    @NotNull(message = ValidationMessage.HOLIDAY_DATE)
    private LocalDate date;

    @NotNull(message = ValidationMessage.HOLIDAY_TYPE)
    private HolidayType holidayType;

}