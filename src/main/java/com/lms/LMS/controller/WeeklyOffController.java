package com.lms.LMS.controller;

import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.WeeklyOffService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.WEEKLYOFF)
public class WeeklyOffController {
    private final WeeklyOffService weeklyOffService;

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<WeeklyOffResponseDto>> getWeeklyOffById(
            @PathVariable Long id) {

        WeeklyOffResponseDto weeklyOff = weeklyOffService.weeklyOffGetById(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        weeklyOff
                )
        );
    }

}
