package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.services.LeaveRequestService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EndpointBundle.LEAVE_REQUEST)
@RequiredArgsConstructor
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;

    @PostMapping(EndpointBundle.CREATE_LEAVE_REQUEST)
    public ResponseEntity<ResponseWrapper<LeaveRequestResponseDto>> createLeaveRequest(
            @Valid @RequestBody LeaveRequestDto requestDto) {

        // Extract authenticated user's email from SecurityContext
        //authentication is an object that represents the currently logged-in user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        //getName() returns the user’s login identifier (the “username” in Spring Security terms).
        //“Give me the username of the currently authenticated user, and store it in a variable called userEmail.”
        String userEmail = authentication.getName();

        LeaveRequestResponseDto response = leaveRequestService.createLeaveRequest(requestDto, userEmail);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(),
                        ValidationMessage.SAVED_SUCCESSFUL,
                        response));
    }

    @org.springframework.web.bind.annotation.GetMapping(EndpointBundle.GET_CC_EMAIL_LEAVE_REQUEST)
    public ResponseEntity<ResponseWrapper<java.util.List<LeaveRequestResponseDto.EmployeeInfo>>> getCcEmails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        java.util.List<LeaveRequestResponseDto.EmployeeInfo> ccEmails = leaveRequestService.getCcEmails(userEmail);

        return ResponseEntity.ok(new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.RETRIEVED_SUCCESSFUL,
                ccEmails));
    }

    // /api/v1/leavemanagement/leaverequests
    // /api/v1/leavemanagement/leaverequests?page=0&size=10
    @GetMapping
    public ResponseEntity<?> getAllLeaveRequests(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        // Non-paginated request
        if (page == null || size == null) {
            List<LeaveRequestResponseDto> leaveRequests = leaveRequestService.getAllLeaveRequests();

            return ResponseEntity.ok(
                    new ResponseWrapper<>(
                            RestApiResponseStatusCode.SUCCESS.getCode(),
                            ValidationMessage.RETRIEVED,
                            leaveRequests));
        }

        // Paginated request
        if (size <= 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_SIZE_MSG);
        }
        if (page < 0) {
            throw new InvalidPageSizeException(ValidationMessage.INVALID_PAGE_INDEX_MSG);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<LeaveRequestResponseDto> leaveRequestPage = leaveRequestService.getAllLeaveRequests(pageable);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        leaveRequestPage));
    }

    @GetMapping(EndpointBundle.GET_LEAVE_REQUEST_BY_ID)
    public ResponseEntity<ResponseWrapper<LeaveRequestResponseDto>> getLeaveRequestById(
            @PathVariable Long id) {

        LeaveRequestResponseDto response =
                leaveRequestService.getLeaveRequestById(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        response
                )
        );
    }

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeaveRequestResponseDto>> updateLeaveRequest(
            @PathVariable Long id,
            @Valid @RequestBody LeaveRequestDto requestDto) {

        // Extract authenticated user's email from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        LeaveRequestResponseDto response = leaveRequestService.updateLeaveRequest(id, requestDto, userEmail);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        response
                )
        );
    }

    @DeleteMapping(EndpointBundle.DELETE_LEAVE_REQUEST)

    public ResponseEntity<ResponseWrapper<Void>> deleteLeaveRequest(
            @PathVariable Long id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        leaveRequestService.deleteLeaveRequest(id, userEmail);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
}