package com.lms.LMS.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarryForwardRequestDto {
    @NotNull(message = "From year is required")
    private Integer fromYear;

    @NotNull(message = "To year is required")
    private Integer toYear;
}