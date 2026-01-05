package com.lms.LMS.services;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.entities.Holiday;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.HolidayMapper;
import com.lms.LMS.repositories.HolidayRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HolidayServiceImpl implements HolidayService {

    private final HolidayRepository holidayRepository;
    private final HolidayMapper holidayMapper;

    @Override
    public HolidayResponseDto updateHoliday(Long id, HolidayRequestDto holidayRequestDto) {
        Holiday existingHoliday = holidayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOT_FOUND)); // 4004

        // Directly update fields (companyId never changes)
        existingHoliday.setName(holidayRequestDto.getName().trim());
        existingHoliday.setDate(holidayRequestDto.getDate());
        existingHoliday.setType(holidayRequestDto.getType().trim());

        Holiday updatedHoliday = holidayRepository.save(existingHoliday);

        return holidayMapper.toResponseDto(updatedHoliday); // 2000
    }

}
