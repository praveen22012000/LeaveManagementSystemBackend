package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LeavePolicyRequestDto;
import com.lms.LMS.dto.response.LeavePolicyResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeavePolicyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.LEAVE_POLICY)
@RequiredArgsConstructor
public class LeavePolicyController {

    private final LeavePolicyService leavePolicyService;

    @PutMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<LeavePolicyResponseDto>> updateLeavePolicy(
            @PathVariable Long id,
            @Valid @RequestBody LeavePolicyRequestDto leavePolicyRequestDto) {

        LeavePolicyResponseDto updatedLeavePolicy =
                leavePolicyService.updateLeavePolicy(id, leavePolicyRequestDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseWrapper<>(
                        RestApiResponseStatusCode.UPDATED.getCode(),
                        ValidationMessage.UPDATED_SUCCESSFULLY,
                        updatedLeavePolicy
                ));
    }
}
