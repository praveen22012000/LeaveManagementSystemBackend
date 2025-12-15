package com.lms.LMS.services;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RoleResponseDto;

public interface RoleService {
    RoleResponseDto updateRole(Long id, RoleRequestDto roleRequestDto);
    RoleResponseDto addRole(RoleRequestDto roleRequestDto);
}