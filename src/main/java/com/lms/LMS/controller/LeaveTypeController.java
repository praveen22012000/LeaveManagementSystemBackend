package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveTypeRequestDto;

import com.lms.LMS.dto.response.LeaveTypeResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.LeaveTypeService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(EndpointBundle.LEAVE_TYPE)
@RequiredArgsConstructor
public class LeaveTypeController {
    private final LeaveTypeService leaveTypeService;

    @PostMapping(EndpointBundle.CREATE_LEAVETYPE)
    public ResponseEntity<LeaveTypeResponseDto> addLeaveType(
            @Valid @RequestBody LeaveTypeRequestDto requestDto) {

        LeaveTypeResponseDto response = leaveTypeService.addLeaveType(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeaveTypeResponseDto>>
    getLeaveTypeByID(@PathVariable Long id) {
        LeaveTypeResponseDto dto = leaveTypeService.getLeaveTypeByid(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        dto
                )
        );
    }

     @GetMapping(EndpointBundle.LEAVE_TYPE_GETALL)
    public ResponseEntity<Page<LeaveTypeResponseDto>> getAllLeaveTypes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
     ){
         Page<LeaveTypeResponseDto> response=leaveTypeService.getAllLeaveTypes(page, size);

         return ResponseEntity.ok(response);
     }

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Void>> deleteLeaveType(@PathVariable Long id) {

        leaveTypeService.deleteLeaveType(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<?>> updateLeaveType(
            @PathVariable Long id,
            @Valid @RequestBody LeaveTypeRequestDto leaveTypeDto) {

        LeaveTypeResponseDto updatedLeaveType =
                leaveTypeService.updateLeaveType(id, leaveTypeDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        Map.of("leaveType", updatedLeaveType)
                ));
    }
}