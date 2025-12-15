package com.lms.LMS.controller;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.ApiResponse;
import com.lms.LMS.dto.response.RolePaginationDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.MissingParameterException;
import com.lms.LMS.services.RoleService;
import com.lms.LMS.utils.EndpointBundle;
import com.lms.LMS.utils.ResponseWrapper;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointBundle.ROLE)
public class RoleController {
    private final RoleService roleService;

    @PostMapping(EndpointBundle.ADD)
    public ResponseEntity<ResponseWrapper<RoleResponseDto>> addRole(
            @RequestBody RoleRequestDto roleRequestDto) {

        RoleResponseDto roleResponseDto = roleService.addRole(roleRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.CREATED.getCode(),
                        ValidationMessage.SUCCESSFUL,
                        roleResponseDto
                )
        );
    }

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
    @GetMapping(EndpointBundle.ROLE_GET)
    public ApiResponse<RolePaginationDto> getAllRoles(@RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "10") int size) {
        if (page < 0 || size <= 0) {
            throw new InvalidPageSizeException("Invalid pagination parameters");
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        RolePaginationDto rolePagination = roleService.getAllRoles(pageable);
        return new ApiResponse<>(
                RestApiResponseStatusCode.SUCCESS.getCode(),
                ValidationMessage.RETRIEVED,
                rolePagination
                );
    }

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

    @DeleteMapping
    public ResponseEntity<ResponseWrapper<Object>> deleteDepartmentWithoutId() {
        throw new MissingParameterException(ValidationMessage.MISSING_PARAMETER);
    }

    @DeleteMapping(EndpointBundle.ID)
    public ResponseEntity<ResponseWrapper<Void>> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        return ResponseEntity.ok(
                new ResponseWrapper<>(
                        RestApiResponseStatusCode.SUCCESS.getCode(),
                        ValidationMessage.SUCCESSFUL,
                        null
                )
        );
    }

}