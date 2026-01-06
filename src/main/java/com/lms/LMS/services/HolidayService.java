package com.lms.LMS.services;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;

import java.util.List;

public interface HolidayService {
    HolidayResponseDto addHoliday(HolidayRequestDto dto);
    HolidayResponseDto updateHoliday(Long id, HolidayRequestDto holidayRequestDto);
    List<HolidayResponseDto> getAllHolidays();

    void deleteHoliday(Long id);
    HolidayResponseDto getHolidayById(Long id);
}