package com.lms.LMS.services;

import com.lms.LMS.dto.response.HolidayResponseDto;

import java.util.List;

public interface HolidayService {
    HolidayResponseDto getHolidayById(Long id);
}