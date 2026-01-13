package com.lms.LMS.services;

import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReportService
{
    public List<LeaveRequestResponseDto> getAllLeaveRequestForDepartmentAndYear(int year, Long departmentId);
}
