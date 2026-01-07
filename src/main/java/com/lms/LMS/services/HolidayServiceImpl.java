package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyResponseDto;
import com.lms.LMS.dto.request.HolidayRequestDto;
import com.lms.LMS.dto.response.HolidayResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Holiday;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.NoResourceFoundException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.HolidayMapper;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.HolidayRepository;
import com.lms.LMS.services.HolidayService;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class HolidayServiceImpl implements HolidayService {

    private final HolidayRepository holidayRepository;
    private final HolidayMapper holidayMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    public HolidayResponseDto addHoliday(HolidayRequestDto dto) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Employee admin = employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NoResourceFoundException(ValidationMessage.EMPLOYEE_ID_NOT_FOUND)
                );

        Company company = admin.getCompany();

        boolean exists = holidayRepository.existsByCompanyAndDate(company, dto.getDate());
        if (exists) {
            throw new AlreadyExistsException(ValidationMessage.HOLIDAY_ALREADY_EXISTS);
        }

        Holiday holiday = holidayMapper.toEntity(dto);
        holiday.setCompany(company);
        Holiday savedHoliday = holidayRepository.save(holiday);
        return holidayMapper.toDto(savedHoliday);
    }

    @Override
    public HolidayResponseDto updateHoliday(Long id, HolidayRequestDto holidayRequestDto) {
        Holiday existingHoliday = holidayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.NOT_FOUND));

        // Directly update fields (companyId never changes)
        existingHoliday.setName(holidayRequestDto.getName().trim());
        existingHoliday.setDate(holidayRequestDto.getDate());
        existingHoliday.setHolidayType(holidayRequestDto.getHolidayType());


        Holiday updatedHoliday = holidayRepository.save(existingHoliday);

        return holidayMapper.toDto(updatedHoliday);
    }
    @Override
    public void deleteHoliday(Long id) {
        Holiday holiday = holidayRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.HOLIDAY_NOT_FOUND));

        holiday.setIsDeleted(true);
        holiday.setUpdatedAt(LocalDateTime.now());

        holidayRepository.save(holiday);
    }
    @Override
    public List<HolidayResponseDto> getAllHolidays() {

        List<Holiday> holidayList = holidayRepository.findAllByIsDeletedFalse();

        if (holidayList.isEmpty()) {
            throw new ResourceNotFoundException(ValidationMessage.HOLIDAYS_NOT_FOUND);
        }
        return holidayMapper.toDtoList(holidayList);
    }
    @Override
    public  HolidayResponseDto getHolidayById(Long id){
        Holiday holiday=holidayRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(ValidationMessage.HOLIDAY_NOT_FOUND));
        return holidayMapper.toDto(holiday);}
}

