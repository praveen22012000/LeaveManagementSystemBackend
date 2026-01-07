package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeeklyOffRequestDto {
    @NotNull(message = ValidationMessage.COMPANY_ID_MISSING)
    private Long companyId;

    @NotEmpty(message = ValidationMessage.WEEKLY_OFF_DAY_REQUIRED)
    private List<DayOfWeek> daysOfWeek;

    @NotNull(message = ValidationMessage.YEAR_IS_REQUIRED)
    private Integer year;


}

