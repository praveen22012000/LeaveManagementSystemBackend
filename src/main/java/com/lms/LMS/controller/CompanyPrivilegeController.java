package com.lms.LMS.controller;

import com.lms.LMS.dto.request.CompanyPrivilegeRequestDto;
import com.lms.LMS.dto.response.CompanyPrivilegeResponseDto;
import com.lms.LMS.services.CompanyPrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/company-privileges")
@RequiredArgsConstructor
public class CompanyPrivilegeController {

    private final CompanyPrivilegeService companyPrivilegeService;

    @PostMapping("/{companyId:\\d+}")
    public ResponseEntity<Map<String, String>> assignPrivilegesToCompany(
            @PathVariable Long companyId,
            @RequestBody CompanyPrivilegeRequestDto dto) {
        companyPrivilegeService.assignPrivilegesToCompany(companyId, dto.getPrivilegeCodes());

        Map<String, String> response = new HashMap<>();
        response.put("message", "Privileges assigned successfully to company");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{companyId:\\d+}")
    public ResponseEntity<CompanyPrivilegeResponseDto> getCompanyPrivileges(@PathVariable Long companyId) {
        CompanyPrivilegeResponseDto response = companyPrivilegeService.getCompanyPrivileges(companyId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{companyId:\\d+}/{privilegeCode}")
    public ResponseEntity<Map<String, String>> removePrivilegeFromCompany(
            @PathVariable Long companyId,
            @PathVariable String privilegeCode) {
        companyPrivilegeService.removePrivilegeFromCompany(companyId, privilegeCode);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Privilege removed successfully from company");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{companyId:\\d+}/check/{privilegeCode}")
    public ResponseEntity<Map<String, Boolean>> checkCompanyPrivilege(
            @PathVariable Long companyId,
            @PathVariable String privilegeCode) {
        boolean hasPrivilege = companyPrivilegeService.hasPrivilege(companyId, privilegeCode);

        Map<String, Boolean> response = new HashMap<>();
        response.put("hasPrivilege", hasPrivilege);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/mine")
    public ResponseEntity<CompanyPrivilegeResponseDto> getMyCompanyPrivileges() {
        CompanyPrivilegeResponseDto response = companyPrivilegeService.getMyCompanyPrivileges();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{companyId:\\d+}/assign-all")
    public ResponseEntity<Map<String, String>> assignAllPrivilegesToCompany(@PathVariable Long companyId) {
        companyPrivilegeService.assignAllPrivilegesToCompany(companyId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "All privileges assigned successfully to company");
        return ResponseEntity.ok(response);
    }
}
