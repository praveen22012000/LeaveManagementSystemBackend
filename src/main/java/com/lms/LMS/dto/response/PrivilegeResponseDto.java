package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrivilegeResponseDto {
    private Long id;
    private String code;
    private String name;
    private String description;
    private String category;
}
