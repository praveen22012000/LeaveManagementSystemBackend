package com.lms.LMS.services;

import com.lms.LMS.dto.request.RoleRequestDto;
import com.lms.LMS.dto.response.RoleResponseDto;
import com.lms.LMS.entities.Role;
import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
import com.lms.LMS.exceptionHandlers.MissingFieldException;
import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
import com.lms.LMS.mapper.RoleMapper;
import com.lms.LMS.repositories.DesignationRepository;
import com.lms.LMS.repositories.RoleRepository;
import com.lms.LMS.utils.ValidationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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


}


//package com.lms.LMS.services;
//
//import com.lms.LMS.dto.request.RoleRequestDto;
//import com.lms.LMS.dto.response.RoleResponseDto;
//import com.lms.LMS.entities.Role;
//import com.lms.LMS.exceptionHandlers.AlreadyExistsException;
//import com.lms.LMS.exceptionHandlers.MissingFieldException;
//import com.lms.LMS.exceptionHandlers.ResourceNotFoundException;
//import com.lms.LMS.mapper.RoleMapper;
//import com.lms.LMS.repositories.DesignationRepository;
//import com.lms.LMS.repositories.RoleRepository;
//import com.lms.LMS.utils.ValidationMessage;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class RoleServiceImpl implements RoleService {
//
//    private final RoleRepository roleRepository;
//    private final RoleMapper roleMapper;
//
//    @Override
//    public RoleResponseDto addRole(RoleRequestDto dto) {
//    public RoleResponseDto updateRole(Long id, RoleRequestDto dto){
//
//            if (dto.getName() == null || dto.getName().isBlank()) {
//                throw new MissingFieldException(ValidationMessage.FIELD_MISSING);
//            }
//
//            if (roleRepository.existsByName(dto.getName().trim())) {
//                Role role = roleRepository.findById(id)
//                        .orElseThrow(() -> new ResourceNotFoundException(ValidationMessage.ROLE_NOT_FOUND));
//
//                String trimmedName = dto.getName().trim();
//
//
//                if (!trimmedName.equalsIgnoreCase(role.getName())
//                        && roleRepository.existsByName(trimmedName)) {
//                    throw new AlreadyExistsException(ValidationMessage.ALREADY_EXIST);
//                }
//
////                Role role = new Role();
//                role.setName(dto.getName().trim());
//                role.setName(trimmedName);
//
//                Role savedRole = roleRepository.save(role);
//                Role updatedRole = roleRepository.save(role);
//
//                return roleMapper.toResponseDto(savedRole);
//                return roleMapper.toResponseDto(updatedRole);
//            }
//        }}}