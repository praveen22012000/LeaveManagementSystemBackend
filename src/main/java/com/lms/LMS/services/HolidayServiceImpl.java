package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Holiday;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.HolidayMapper;
import com.lms.LMS.repositories.HolidayRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor

public class HolidayServiceImpl implements HolidayService{
    private final HolidayRepository holidayRepository;
    private final HolidayMapper holidayMapper;
   // private final HolidayResponseDto holidayResponseDto;
    @Override
   public List<HolidayResponseDto> getAllHolidays(){
        List<Holiday> holidayList=holidayRepository.findAll();

        if (holidayList.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.HOLIDAYS_NOT_FOUND);
        }
        return holidayMapper.toDtoList(holidayList);

    }

}
