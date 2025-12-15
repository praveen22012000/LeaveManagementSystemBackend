package com.lms.LMS.services;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RolePaginationDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RoleService {
    RoleResponseDto updateRole(Long id, RoleRequestDto roleRequestDto);
    RoleResponseDto addRole(RoleRequestDto roleRequestDto);
    RoleResponseDto getRoleById(Long id);
    void deleteRole(Long id);
    RolePaginationDto getAllRoles(Pageable pageable);

}