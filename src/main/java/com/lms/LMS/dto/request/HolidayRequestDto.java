package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class HolidayRequestDto {

    @NotBlank(message = ValidationMessage.HOLIDAY_NAME)
    private String name;

    @NotNull(message = ValidationMessage.HOLIDAY_DATE)
    private LocalDate date;

    @NotBlank(message = ValidationMessage.HOLIDAY_TYPE)
    private String type; // e.g., "Public Holiday"

}

