package com.lms.LMS.controller;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.HolidayService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.HOLIDAY)
public class HolidayController {
    private final HolidayService holidayService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateHoliday(@PathVariable Long id,
            @Valid @RequestBody HolidayRequestDto holidayRequestDto) {
        HolidayResponseDto updatedHoliday =
                holidayService.updateHoliday(id, holidayRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        updatedHoliday
                )
        );
    }

}
