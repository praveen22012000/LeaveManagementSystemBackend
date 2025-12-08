package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "department.id", target = "departmentId")
    @Mapping(source = "designation.id", target = "designationId")
    @Mapping(source = "joinDate", target = "joinDate", dateFormat = "yyyy-MM-dd")
    EmployeeResponseDto toResponseDto(Employee employee);

    List<EmployeeResponseDto> toResponseDtoList(List<Employee> employees);

}
