package com.lms.LMS.services;

import com.lms.LMS.dto.request.WeeklyOffRequestDto;
import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WeeklyOffService {
    List<WeeklyOffResponseDto> addWeeklyOff(Long companyId, WeeklyOffRequestDto requestDto);
    List<WeeklyOffResponseDto> getActiveWeeklyOffsForEmployee();

}
