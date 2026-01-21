package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyPrivilegeResponseDto {
    private Long companyId;
    private String companyName;
    private List<PrivilegeResponseDto> privileges;
}
