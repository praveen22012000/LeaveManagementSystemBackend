package com.lms.LMS.services;

import com.lms.LMS.dto.request.PrivilegeRequestDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;

import java.util.List;

public interface PrivilegeService {
    PrivilegeResponseDto createPrivilege(PrivilegeRequestDto dto);

    List<PrivilegeResponseDto> getAllPrivileges();

    List<PrivilegeResponseDto> getPrivilegesByCategory(String category);

    PrivilegeResponseDto getPrivilegeByCode(String code);
}