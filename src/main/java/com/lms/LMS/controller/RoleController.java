package com.lms.LMS.controller;


import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.services.RoleService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.ROLE)
public class RoleController {
    private final RoleService roleService;


    @PutMapping(EndpointBundle.ROLE_PUT)
    public ResponseEntity<ResponseWrapper<RoleResponseDto>> updateRole(
            @PathVariable Long id,
            @RequestBody RoleRequestDto roleRequestDto) {

        RoleResponseDto roleResponseDto = roleService.updateRole(id, roleRequestDto);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.SUCCESSFUL,
                        roleResponseDto
                )
        );
    }

}
