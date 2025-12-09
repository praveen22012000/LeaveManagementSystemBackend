package com.lms.LMS.repositories;

import com.lms.LMS.entities.Company;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    boolean existsByEmailAndIdNot(@NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY) @Email(message = ValidationMessage.INVALID_EMAIL) String email, Long id);

    boolean existsByNameAndIdNot(@NotBlank(message = ValidationMessage.MISS_FIELD_REQUIREMENT) @Size(min = 2, max = 100, message = ValidationMessage.INVALID_INPUT) String name, Long id);

    boolean existsByPhoneNumberAndIdNot(@NotNull(message = ValidationMessage.MISS_FIELD_REQUIREMENT) Long phoneNumber, Long id);
}
