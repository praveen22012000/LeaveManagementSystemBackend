package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeaveRequestService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_REQUEST)
@RequiredArgsConstructor
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;

    @PostMapping(EndpointBundle.CREATE_LEAVE_REQUEST)
    public ResponseEntity<ResponseWrapper<LeaveRequestResponseDto>> createLeaveRequest(
            @Valid @RequestBody LeaveRequestDto requestDto) {

        // Extract authenticated user's email from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        LeaveRequestResponseDto response = leaveRequestService.createLeaveRequest(requestDto, userEmail);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(),
                        ValidationMessage.SAVED_SUCCESSFUL,
                        response));
    }

    @org.springframework.web.bind.annotation.GetMapping(EndpointBundle.GET_CC_EMAIL_LEAVE_REQUEST)
    public ResponseEntity<ResponseWrapper<java.util.List<String>>> getCcEmails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        java.util.List<String> ccEmails = leaveRequestService.getCcEmails(userEmail);

        return ResponseEntity.ok(new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.RETRIEVED_SUCCESSFUL,
                ccEmails));
    }

}
