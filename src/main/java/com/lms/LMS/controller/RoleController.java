package com.lms.LMS.controller;

import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.RoleService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequestMapping(EndpointBundle.ROLE)
@RequiredArgsConstructor

public class RoleController {

    private final RoleService roleService;

    @GetMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<RoleResponseDto>> getRoleById(@PathVariable Long id) {
        RoleResponseDto role = roleService.getRoleById(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.RETRIEVED,
                        role
                )
        );
    }
}
