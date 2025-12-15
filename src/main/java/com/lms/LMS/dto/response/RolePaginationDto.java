package com.lms.LMS.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RolePaginationDto {
    private int page;
    private int size;
    private long totalRecords;
    private int totalPages;
    private List<RoleResponseDto> roles;
}
