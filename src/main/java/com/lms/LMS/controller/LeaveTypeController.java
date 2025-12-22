package com.lms.LMS.controller;

import com.lms.LMS.dto.response.DepartmentResponseDto;
import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVETYPE)
@RequiredArgsConstructor
public class LeaveTypeController {
    @Autowired
    private LeaveTypeService leaveTypeService;
@GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeaveTypeResponseDto>> getLeaveTypeByID(@PathVariable Long id) {

    LeaveTypeResponseDto dto= leaveTypeService.getLeaveTypeByid(id);
    return ResponseEntity.ok(
            new ResponseWrapper<>(
                    RestApiResponseStatusCode.SUCCESS.getCode(),
                    ValidationMessage.RETRIEVED,
                    dto
            )
    );
}
@GetMapping
    public ResponseEntity<ResponseWrapper<Object>> getLeaveTypeWithoutId(){
    throw new MissingParameterException(ValidationMessage.LEAVE_TYPE_ID_MISSING);
}
}
