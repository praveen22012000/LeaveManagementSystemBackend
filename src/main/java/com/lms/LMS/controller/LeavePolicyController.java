package com.lms.LMS.controller;

import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeavePolicyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVE_POLICY)
@RequiredArgsConstructor
public class LeavePolicyController {
    public final LeavePolicyService leavePolicyService;

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<LeavePolicyResponseDto>>> getAllLeavePolicies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size
    ) {

        Page<LeavePolicyResponseDto> leavePolicyPage = leavePolicyService.getAllLeavePolicies(page, size);

        ResponseWrapper<Page<LeavePolicyResponseDto>> response =
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        leavePolicyPage
                );

        return ResponseEntity.ok(response);
    }
}
