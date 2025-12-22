
package com.lms.LMS.dto.response;

import lombok.Data;

@Data
public class DesignationResponseDto {
    private Long id;
    private String name;
    private Long departmentId;
    private String departmentName;
}