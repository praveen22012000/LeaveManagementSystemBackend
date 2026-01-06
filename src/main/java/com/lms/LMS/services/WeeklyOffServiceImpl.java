package com.lms.LMS.services;

import com.lms.LMS.dto.request.WeeklyOffRequestDto;
import com.lms.LMS.dto.response.WeeklyOffResponseDto;
import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.WeeklyOff;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.WeeklyOffMapper;
import com.lms.LMS.repositories.CompanyRepository;
import com.lms.LMS.repositories.WeeklyOffRepository;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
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

    @Override
    @Transactional
    public List<WeeklyOffResponseDto> addWeeklyOff(Long companyId, WeeklyOffRequestDto requestDto) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ValidationMessage.COMPANY_NOT_FOUND
                ));

        // 🔴 Step 1: Deactivate existing active weekly offs
        List<WeeklyOff> activeWeeklyOffs =
                weeklyOffRepository.findByCompanyIdAndIsActiveTrue(companyId);

        for (WeeklyOff off : activeWeeklyOffs) {
            off.setIsActive(false);
        }
        weeklyOffRepository.saveAll(activeWeeklyOffs);

        // 🟢 Step 2: Save new weekly offs as ACTIVE
        List<WeeklyOffResponseDto> responseList = new ArrayList<>();

        for (DayOfWeek day : requestDto.getDaysOfWeek()) {

            WeeklyOff weeklyOff = weeklyOffMapper.toEntity(requestDto, company);
            weeklyOff.setDayOfWeek(day);
            weeklyOff.setIsActive(true); // ⭐ VERY IMPORTANT

            WeeklyOff saved = weeklyOffRepository.save(weeklyOff);
            responseList.add(weeklyOffMapper.toResponse(saved));
        }

        return responseList;
    }



    @Override
    public WeeklyOffResponseDto weeklyOffGetById(Long id) {
        WeeklyOff weeklyOff = weeklyOffRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.NOT_FOUND)
                );
        return weeklyOffMapper.toResponse(weeklyOff);
    }

}
