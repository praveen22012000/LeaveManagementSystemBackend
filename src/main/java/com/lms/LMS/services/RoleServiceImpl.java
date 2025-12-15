package com.lms.LMS.services;


import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.entities.Role;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.RoleMapper;
import com.lms.LMS.repositories.RoleRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponseDto getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));
        return roleMapper.toDto(role);
    }
}





