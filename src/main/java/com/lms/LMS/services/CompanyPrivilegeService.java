package com.lms.LMS.services;

import com.lms.LMS.dto.response.CompanyPrivilegeResponseDto;

import java.util.List;

public interface CompanyPrivilegeService {
    void assignPrivilegesToCompany(Long companyId, List<String> privilegeCodes);

    CompanyPrivilegeResponseDto getCompanyPrivileges(Long companyId);

    void removePrivilegeFromCompany(Long companyId, String privilegeCode);

    boolean hasPrivilege(Long companyId, String privilegeCode);

    CompanyPrivilegeResponseDto getMyCompanyPrivileges();

    void assignAllPrivilegesToCompany(Long companyId);
}
