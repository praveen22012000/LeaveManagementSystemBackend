package com.lms.LMS.controller;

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
@RestController
@RequestMapping(EndpointBundle.HOLIDAY)
@RequiredArgsConstructor
public class HolidayController {

   private final HolidayService holidayService;

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<HolidayResponseDto>> getByIdHoliday(@PathVariable Long id) {
        if (id == null) {
            throw new MissingParameterException(ValidationMessage.HOLIDAY_ID_MISSING);
        }
        HolidayResponseDto holidayResponseDto=holidayService.getHolidayById(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        holidayResponseDto
                ))
                ;

    }
}
