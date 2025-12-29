package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CcConfigForSingleRoleRequestDto;
import com.lms.LMS.dto.request.LeaveNotificationConfigRequestDto;
import com.lms.LMS.dto.response.LeaveNotificationConfigResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.JwtService;
import com.lms.LMS.services.LeaveNotificationConfigService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_NOTIFICATION_CONFIG)
@RequiredArgsConstructor
public class LeaveNotificationConfigController {
        private final LeaveNotificationConfigService service;
        private final JwtService jwtService;

        @PostMapping(EndpointBundle.CREATE_LEAVE_NOTIFICATION_CONFIG)
        public ResponseEntity<ResponseWrapper<LeaveNotificationConfigResponseDto>> createOrUpdateConfig(
                        @Valid @RequestBody LeaveNotificationConfigRequestDto requestDto) {

                LeaveNotificationConfigResponseDto response = service.createOrUpdateConfig(requestDto);

                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(new ResponseWrapper<>(
                                                RestApiResponseStatusCode.CREATED.getCode(),
                                                ValidationMessage.SAVED_SUCCESSFUL,
                                                response));
        }

        @PostMapping(EndpointBundle.ADD_CC_CONFIG_BY_ROLE)
        public ResponseEntity<ResponseWrapper<LeaveNotificationConfigResponseDto>> addOrUpdateCcConfigForRole(
                        @Valid @RequestBody CcConfigForSingleRoleRequestDto requestDto) {

                LeaveNotificationConfigResponseDto response = service.addOrUpdateCcConfigForRole(requestDto);

                return ResponseEntity.ok(
                                new ResponseWrapper<>(
                                                RestApiResponseStatusCode.SUCCESS.getCode(),
                                                "CC configuration updated successfully for role",
                                                response));
        }

        @GetMapping(EndpointBundle.GET_TO_RECIPIENT_FOR_LOGGED_IN_EMPLOYEE)
        public ResponseEntity<ResponseWrapper<String>> getToRecipientForLoggedInEmployee() {
                // Get the authenticated user's email from SecurityContext
                String employeeEmail = SecurityContextHolder.getContext()
                                .getAuthentication()
                                .getName();

                // Get the TO recipient email for this employee
                String toRecipient = service.getToRecipientByEmployee(employeeEmail);

                return ResponseEntity.ok(
                                new ResponseWrapper<>(
                                                RestApiResponseStatusCode.SUCCESS.getCode(),
                                                "TO recipient fetched successfully",
                                                toRecipient));
        }

}
