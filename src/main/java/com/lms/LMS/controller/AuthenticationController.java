package com.lms.LMS.controller;

import com.lms.LMS.dto.request.LoginDto;
import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.AuthenticationService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(EndpointBundle.AUTH)
@CrossOrigin(origins = "*")
public class AuthenticationController
{
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping(EndpointBundle.LOGIN)
    public ResponseEntity<ResponseWrapper<AuthenticationResponseDto>> login(@Valid @RequestBody LoginDto request)
    {
        AuthenticationResponseDto response = authenticationService.login(request);

        ResponseWrapper<AuthenticationResponseDto> wrapper = new ResponseWrapper<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                RestApiResponseStatusCode.SUCCESS.getMessage(),
                response);

        return ResponseEntity.ok(wrapper);
    }
}
