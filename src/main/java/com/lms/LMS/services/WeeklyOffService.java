package com.lms.LMS.services;


import com.lms.LMS.dto.response.WeeklyOffResponseDto;

public interface WeeklyOffService {
    WeeklyOffResponseDto weeklyOffGetById(Long id);
}
