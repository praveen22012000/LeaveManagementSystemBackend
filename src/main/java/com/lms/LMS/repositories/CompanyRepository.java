package com.lms.LMS.repositories;

import com.lms.LMS.entities.Company;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByName(String name);
    Optional<Company> findByPhoneNumber(Long phoneNumber);
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(@NotBlank(message = ValidationMessage.EMAIL_NOT_EMPTY) @Email(message = ValidationMessage.INVALID_EMAIL) String email, Long id);

    boolean existsByNameAndIdNot(@NotBlank(message = ValidationMessage.MISS_FIELD_REQUIREMENT) @Size(min = 2, max = 100, message = ValidationMessage.INVALID_INPUT) String name, Long id);

    boolean existsByPhoneNumberAndIdNot(@NotNull(message = ValidationMessage.MISS_FIELD_REQUIREMENT) Long phoneNumber, Long id);

    @Query("SELECT c FROM Company c JOIN c.employee e WHERE e.id = :employeeId")
    Optional<Company> findByEmployeeId(@Param("employeeId") Long employeeId);
}
