package com.lms.LMS.services;

import com.lms.LMS.dto.request.PrivilegeRequestDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;
import com.lms.LMS.entities.Privilege;
import com.lms.LMS.mapper.PrivilegeMapper;
import com.lms.LMS.repositories.PrivilegeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrivilegeServiceImpl implements PrivilegeService {

    private final PrivilegeRepository privilegeRepository;
    private final PrivilegeMapper privilegeMapper;

    @Override
    public PrivilegeResponseDto createPrivilege(PrivilegeRequestDto dto) {
        // Check if privilege with same code already exists
        privilegeRepository.findByCode(dto.getCode()).ifPresent(p -> {
            throw new RuntimeException("Privilege with code " + dto.getCode() + " already exists");
        });

        Privilege privilege = privilegeMapper.toEntity(dto);
        Privilege savedPrivilege = privilegeRepository.save(privilege);
        return privilegeMapper.toDto(savedPrivilege);
    }

    @Override
    public List<PrivilegeResponseDto> getAllPrivileges() {
        List<Privilege> privileges = privilegeRepository.findAll();
        return privilegeMapper.toDtoList(privileges);
    }

    @Override
    public List<PrivilegeResponseDto> getPrivilegesByCategory(String category) {
        List<Privilege> privileges = privilegeRepository.findByCategory(category);
        return privilegeMapper.toDtoList(privileges);
    }

    @Override
    public PrivilegeResponseDto getPrivilegeByCode(String code) {
        Privilege privilege = privilegeRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Privilege not found with code: " + code));
        return privilegeMapper.toDto(privilege);
    }
}
