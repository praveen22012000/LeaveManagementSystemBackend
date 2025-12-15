package com.lms.LMS.services;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RolePaginationDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.entities.Role;
import com.lms.LMS.exceptionHandlers.InvalidParameterException;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.InvalidPageSizeException;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.enums.RestApiResponseStatusCode;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.RoleMapper;
import com.lms.LMS.repositories.RoleRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {


    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;


    @Override
    public RoleResponseDto addRole(RoleRequestDto dto) {

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }

        if (roleRepository.existsByName(dto.getName().trim())) {
            throw new AlreadyExistsException(ValidationMessage.ALREADY_EXIST);
        }

        Role role = new Role();
        role.setName(dto.getName().trim());

        Role savedRole = roleRepository.save(role);

        return roleMapper.toResponseDto(savedRole);
    }

    @Override
    public RolePaginationDto getAllRoles(Pageable pageable) {
        int page = pageable.getPageNumber();
        int size = pageable.getPageSize();

        if (size <= 0 || page < 0) {
            System.out.println("Test "+page+size);
            throw new InvalidPageSizeException("Invalid pagination parameters: size must be >0 and page must be >=0");
        }


        Page<Role> rolePage = roleRepository.findAll(pageable);

        if (page >= rolePage.getTotalPages() && rolePage.getTotalPages() != 0) {
            throw new ResourceNotFoundException("Requested page not found");
        }

        List<RoleResponseDto> roles = rolePage.getContent().stream()
                .map(role -> new RoleResponseDto(role.getId(), role.getName()))
                .collect(Collectors.toList());

        return new RolePaginationDto(
                rolePage.getNumber(),
                rolePage.getSize(),
                rolePage.getTotalElements(),
                rolePage.getTotalPages(),
                roles
        );
    }


    @Override
    public RoleResponseDto updateRole(Long id, RoleRequestDto dto) {

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
        }

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));

        String trimmedName = dto.getName().trim();


        if (!trimmedName.equalsIgnoreCase(role.getName())
                && roleRepository.existsByName(trimmedName)) {
            throw new AlreadyExistsException(ValidationMessage.ALREADY_EXIST);
        }

        role.setName(trimmedName);

        Role updatedRole = roleRepository.save(role);

        return roleMapper.toResponseDto(updatedRole);
    }
    @Override
    public RoleResponseDto getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));
        return roleMapper.toDto(role);
    }


    @Override
    public void deleteRole(Long id) {

        if (id <= 0) {
            throw new InvalidParameterException(
                    ValidationMessage.DEPARTMENT_ID_INVALID
            );
        }

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));

        // Remove role from employees first (VERY IMPORTANT)
        if (role.getEmployee() != null) {
            role.getEmployee().forEach(employee ->
                    employee.getRole().remove(role));
        }

        roleRepository.delete(role);
    }


}


