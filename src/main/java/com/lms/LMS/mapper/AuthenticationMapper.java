package com.lms.LMS.mapper;

import com.lms.LMS.dto.response.AuthenticationResponseDto;
import com.lms.LMS.entities.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthenticationMapper
{

    @Mapping(target = "accessToken", ignore = true) // set JWT token manually
    @Mapping(target = "expiresIn", ignore = true)  // set expiration manually
    AuthenticationResponseDto toAuthenticationResponse(Employee employee);
}
