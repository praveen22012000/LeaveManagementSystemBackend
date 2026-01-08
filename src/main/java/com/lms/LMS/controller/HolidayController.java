package com.lms.LMS.controller;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.HolidayService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.LEAVE_CONFIGURATION_HOLIDAY)
@RequiredArgsConstructor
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
    @DeleteMapping(EndpointBundle.ID)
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