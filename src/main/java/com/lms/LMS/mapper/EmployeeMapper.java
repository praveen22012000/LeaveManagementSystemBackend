package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.EmployeeRequestDto;
import com.lms.LMS.dto.response.EmployeeResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
   Employee toEntity(EmployeeRequestDto dto);

   @Mapping(target = "employeeId", source = "id")
   @Mapping(target = "companyId", source = "company.id")
   @Mapping(target = "departmentId", source = "department.id")
   @Mapping(target = "designationId", source = "designation.id")
   @Mapping(target = "roleIds", source = "role", qualifiedByName = "rolesToIds")
   @Mapping(target = "joinDate", source = "joinDate", dateFormat = "yyyy-MM-dd")
   EmployeeResponseDto toResponseDto(Employee employee);
   List<EmployeeResponseDto> toResponseDtoList(List<Employee> employees);

   @Named("rolesToIds")
   default List<Long> rolesToIds(List<Role> roles) {
      if (roles == null) return null;
      return roles.stream().map(Role::getId).collect(Collectors.toList());
}

}
