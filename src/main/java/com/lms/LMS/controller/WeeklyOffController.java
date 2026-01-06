package com.lms.LMS.controller;

import com.lms.LMS.dto.request.WeeklyOffRequestDto;
import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.WeeklyOffService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.WEEKLYOFF)
@RequiredArgsConstructor
public class WeeklyOffController {

    private final WeeklyOffService weeklyOffService;

    @PostMapping(EndpointBundle.ADD)
    public ResponseEntity<ResponseWrapper<List<WeeklyOffResponseDto>>> addWeeklyOff(
            @Valid @RequestBody WeeklyOffRequestDto requestDto
    ) {
        List<WeeklyOffResponseDto> savedWeeklyOff =
                weeklyOffService.addWeeklyOff(requestDto.getCompanyId(), requestDto);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(),
                        ValidationMessage.SAVED_SUCCESSFUL,
                        savedWeeklyOff
                )
        );
    }

}
