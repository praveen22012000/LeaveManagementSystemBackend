package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.LeaveRequest;
import com.lms.LMS.mapper.LeaveRequestMapper;
import com.lms.LMS.repositories.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService
{
    public final LeaveRequestRepository leaveRequestRepository;
    public final LeaveRequestMapper leaveRequestMapper;

    public List<LeaveRequestResponseDto> getAllLeaveRequestForDepartmentAndYear(int year, Long departmentId)
    {
        LocalDate startOfYear= LocalDate.of(year,1,1);

        LocalDate endOfYear= LocalDate.of(year,12,31);

        List<LeaveRequest> leave_requests= leaveRequestRepository.findByStartDateBetweenAndEmployee_Department_Id(startOfYear,endOfYear,departmentId);

        List<LeaveRequestResponseDto> leaveRequestResponseDtos= leave_requests.stream().map(leaveRequestMapper::toResponseDto).toList();

        return leaveRequestResponseDtos;
    }
}
