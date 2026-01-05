package com.lms.LMS.services;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;

public interface HolidayService {
    HolidayResponseDto updateHoliday(Long id, HolidayRequestDto holidayRequestDto);
}
