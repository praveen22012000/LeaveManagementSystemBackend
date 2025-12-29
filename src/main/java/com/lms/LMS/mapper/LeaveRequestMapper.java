package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.LeaveRequestDto;
import com.lms.LMS.dto.response.LeaveRequestResponseDto;
import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.LeaveRequest;
import com.lms.LMS.entities.LeaveRequestCc;
import com.lms.LMS.entities.LeaveType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface LeaveRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "leaveType", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "leaveDuration", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "toEmail", ignore = true)
    @Mapping(target = "ccEmails", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LeaveRequest toEntity(LeaveRequestDto dto);

    @Mapping(source = "leaveType", target = "leaveType", qualifiedByName = "mapLeaveType")
    @Mapping(source = "employee", target = "employee", qualifiedByName = "mapEmployee")
    @Mapping(source = "toEmail", target = "toEmail", qualifiedByName = "mapEmployee")
    @Mapping(source = "ccEmails", target = "ccEmails", qualifiedByName = "mapCcEmails")
    LeaveRequestResponseDto toResponseDto(LeaveRequest entity);

    @Named("mapLeaveType")
    default LeaveRequestResponseDto.LeaveTypeInfo mapLeaveType(LeaveType leaveType) {
        if (leaveType == null) {
            return null;
        }
        return new LeaveRequestResponseDto.LeaveTypeInfo(
                leaveType.getId(),
                leaveType.getLeaveType());
    }

    @Named("mapEmployee")
    default LeaveRequestResponseDto.EmployeeInfo mapEmployee(Employee employee) {
        if (employee == null) {
            return null;
        }
        return new LeaveRequestResponseDto.EmployeeInfo(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail());
    }

    @Named("mapCcEmails")
    default List<LeaveRequestResponseDto.EmployeeInfo> mapCcEmails(List<LeaveRequestCc> ccEmails) {
        if (ccEmails == null) {
            return null;
        }
        return ccEmails.stream()
                .map(cc -> mapEmployee(cc.getEmployee()))
                .collect(Collectors.toList());
    }
}
