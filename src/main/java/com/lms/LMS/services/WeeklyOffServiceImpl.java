package com.lms.LMS.services;

import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.entities.WeeklyOff;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.WeeklyOffMapper;
import com.lms.LMS.repositories.WeeklyOffRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WeeklyOffServiceImpl implements WeeklyOffService{
    private final WeeklyOffRepository weeklyOffRepository;
    private final WeeklyOffMapper weeklyOffMapper;

    @Override
    public WeeklyOffResponseDto weeklyOffGetById(Long id) {
        WeeklyOff weeklyOff = weeklyOffRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.NOT_FOUND)
                );
        return weeklyOffMapper.toResponse(weeklyOff);
    }

}
