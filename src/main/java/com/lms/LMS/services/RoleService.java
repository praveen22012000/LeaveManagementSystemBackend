package com.lms.LMS.services;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RolePaginationDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import org.springframework.data.domain.Pageable;

public interface RoleService {
    RoleResponseDto updateRole(Long id, RoleRequestDto roleRequestDto);
    RoleResponseDto addRole(RoleRequestDto roleRequestDto);
    RolePaginationDto getAllRoles(Pageable pageable);

}