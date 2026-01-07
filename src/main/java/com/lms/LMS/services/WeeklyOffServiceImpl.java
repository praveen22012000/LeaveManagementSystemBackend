package com.lms.LMS.services;

import com.lms.LMS.dto.request.WeeklyOffRequestDto;
import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.WeeklyOff;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.WeeklyOffMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.EmployeeRepository;
import com.lms.LMS.repositories.WeeklyOffRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeeklyOffServiceImpl implements WeeklyOffService{
    private final WeeklyOffRepository weeklyOffRepository;
    private final CompanyRepository companyRepository;
    private final WeeklyOffMapper weeklyOffMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public List<WeeklyOffResponseDto> addWeeklyOff(Long companyId, WeeklyOffRequestDto requestDto) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.COMPANY_NOT_FOUND
                ));


        List<WeeklyOff> activeWeeklyOffs =
                weeklyOffRepository.findByCompanyIdAndIsActiveTrue(companyId);

        for (WeeklyOff off : activeWeeklyOffs) {
            off.setIsActive(false);
        }
        weeklyOffRepository.saveAll(activeWeeklyOffs);


        List<WeeklyOffResponseDto> responseList = new ArrayList<>();

        for (DayOfWeek day : requestDto.getDaysOfWeek()) {

            WeeklyOff weeklyOff = weeklyOffMapper.toEntity(requestDto, company);
            weeklyOff.setDayOfWeek(day);
            weeklyOff.setIsActive(true);

            WeeklyOff saved = weeklyOffRepository.save(weeklyOff);
            responseList.add(weeklyOffMapper.toResponse(saved));
        }

        return responseList;
    }


    @Override
    public List<WeeklyOffResponseDto> getActiveWeeklyOffsForEmployee() {

        // 1. Get logged-in employee email
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // 2. Fetch employee
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.NOT_FOUND
                ));

        // 3. Get companyId from employee
        Long companyId = employee.getCompany().getId();

        // 4. Fetch active weekly offs for that company
        List<WeeklyOff> weeklyOffs =
                weeklyOffRepository.findByCompanyIdAndIsActiveTrue(companyId);

        // 5. Map to response DTO
        return weeklyOffs.stream()
                .map(weeklyOffMapper::toResponse)
                .toList();
    }



}
