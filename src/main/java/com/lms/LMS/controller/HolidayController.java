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
@RequestMapping(EndpointBundle.LEAVE_CONFIGURATION_HOLIDAY)
public class HolidayController {
    private final HolidayService holidayService;

    @PostMapping(EndpointBundle.HOLIDAY_ADD)
    public ResponseEntity<ResponseWrapper<HolidayResponseDto>> addHoliday(
            @Valid @RequestBody HolidayRequestDto holidayRequestDto) {

        HolidayResponseDto response =
                holidayService.addHoliday(holidayRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(),
                        ValidationMessage.SAVED_SUCCESSFUL,
                        response
                )
        );
    }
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
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper<Void>> deleteHoliday(@PathVariable Long id) {
        holidayService.deleteHoliday(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
}