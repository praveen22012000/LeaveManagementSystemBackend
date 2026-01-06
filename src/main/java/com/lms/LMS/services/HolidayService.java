package com.lms.LMS.services;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;

public interface HolidayService {
    HolidayResponseDto addHoliday(HolidayRequestDto dto);
    HolidayResponseDto updateHoliday(Long id, HolidayRequestDto holidayRequestDto);

    void deleteHoliday(Long id);
}