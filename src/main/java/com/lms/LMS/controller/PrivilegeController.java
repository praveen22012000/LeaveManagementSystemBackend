package com.lms.LMS.controller;

import com.lms.LMS.dto.request.PrivilegeRequestDto;
import com.lms.LMS.dto.response.PrivilegeResponseDto;
import com.lms.LMS.services.PrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/privileges")
@RequiredArgsConstructor
public class PrivilegeController {

    private final PrivilegeService privilegeService;

    @PostMapping
    public ResponseEntity<PrivilegeResponseDto> createPrivilege(@RequestBody PrivilegeRequestDto dto) {
        PrivilegeResponseDto response = privilegeService.createPrivilege(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PrivilegeResponseDto>> getAllPrivileges() {
        List<PrivilegeResponseDto> privileges = privilegeService.getAllPrivileges();
        return ResponseEntity.ok(privileges);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<PrivilegeResponseDto>> getPrivilegesByCategory(@PathVariable String category) {
        List<PrivilegeResponseDto> privileges = privilegeService.getPrivilegesByCategory(category);
        return ResponseEntity.ok(privileges);
    }

    @GetMapping("/{code}")
    public ResponseEntity<PrivilegeResponseDto> getPrivilegeByCode(@PathVariable String code) {
        PrivilegeResponseDto privilege = privilegeService.getPrivilegeByCode(code);
        return ResponseEntity.ok(privilege);
    }
}

