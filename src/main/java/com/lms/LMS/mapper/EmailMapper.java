package com.lms.LMS.mapper;

import com.lms.LMS.dto.request.EmailRequestDto;
import com.lms.LMS.dto.response.EmailResponseDto;
import com.lms.LMS.entities.Email;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmailMapper {
    // Request DTO
    Email toEntity(EmailRequestDto dto);

    // Response DTO
    EmailResponseDto toResponseDto(Email entity);

    List<EmailResponseDto> toResponseDtoList(List<Email> entities);

    // Update existing entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(EmailRequestDto dto, @MappingTarget Email entity);
}

