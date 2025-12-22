package com.lms.LMS.controller;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_TYPE)
@RequiredArgsConstructor
public class LeaveTypeController {
     private final LeaveTypeService leaveTypeService;

     @GetMapping(EndpointBundle.LEAVE_TYPE_GETALL)
    public ResponseEntity<Page<LeaveTypeResponseDto>> getAllLeaveTypes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
     ){
         Page<LeaveTypeResponseDto> response=leaveTypeService.getAllLeaveTypes(page, size);

         return ResponseEntity.ok(response);
     }
}
