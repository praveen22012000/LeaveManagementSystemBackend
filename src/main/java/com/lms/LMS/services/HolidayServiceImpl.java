
package com.lms.LMS.services;

import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Holiday;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.repositories.HolidayRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class HolidayServiceImpl implements HolidayService {

    private final HolidayRepository holidayRepository;




    @Override
    public void deleteHoliday(Long id) {
        Holiday holiday = holidayRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.HOLIDAY_NOT_FOUND));

        holiday.setIsDeleted(true);
        holiday.setUpdatedAt(LocalDateTime.now());

        holidayRepository.save(holiday);
    }
}