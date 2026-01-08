package com.lms.LMS.dto.request;

import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarryForwardRequestDto {
    @NotNull(message = ValidationMessage.FROM_YEAR)
    private Integer fromYear;

    @NotNull(message = ValidationMessage.TO_YEAR)
    private Integer toYear;
}