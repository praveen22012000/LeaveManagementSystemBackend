package com.lms.LMS.repositories;

import com.lms.LMS.entities.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {
    boolean existsByCompanyIdAndDate(Long companyId, LocalDate date);

    Optional<Holiday> findByIdAndIsDeletedFalse(Long id);
}