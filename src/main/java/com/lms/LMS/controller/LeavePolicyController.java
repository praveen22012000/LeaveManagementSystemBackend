package com.lms.LMS.controller;

import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.LeavePolicyService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointBundle.LEAVEPOLICY)
@RequiredArgsConstructor
public class LeavePolicyController {
    private final LeavePolicyService leavePolicyService;

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Object>> deleteLeavePolicy(@PathVariable Long id) {

        leavePolicyService.deleteLeavePolicy(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.DELETED.getCode(),
                        ValidationMessage.DELETE_SUCCESS,
                        null
                )
        );
    }
}
