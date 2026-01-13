package com.lms.LMS.controller;

import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.ReportService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.REPORT)
@RequiredArgsConstructor
public class ReportController
{
    private final ReportService reportService;

    @GetMapping
    public ResponseEntity<ResponseWrapper<?>> getAllLeaveRequestForDepartmentWithinSpecificDate(@RequestParam int year, @RequestParam Long departmentId)
    {
        List<LeaveRequestResponseDto> responseDto= reportService.getAllLeaveRequestForDepartmentAndYear(year,departmentId);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(RestApiResponseStatusCode.SUCCESS.getCode(), ValidationMessage.RETRIEVED,responseDto));


    }

}
