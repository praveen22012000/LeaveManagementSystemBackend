package com.lms.LMS.dto.request;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyPrivilegeRequestDto {
    private Long companyId;
    private List<String> privilegeCodes;
}