package com.lms.LMS.controller;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.HolidayService;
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

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.LEAVE_CONFIGURATION_HOLIDAY)
public class HolidayController {
    private final HolidayService holidayService;
    @GetMapping
    public ResponseEntity<ResponseWrapper<List<HolidayResponseDto>>> getHolidays(){
        List<HolidayResponseDto> holidays=holidayService.getAllHolidays();
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        holidays
                )
        );
    }



}
