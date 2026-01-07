package com.lms.LMS.repositories;

import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {
    List<Holiday> findByCompanyId(Long companyId);
    boolean existsByCompanyAndDate(Company company, LocalDate date);

    boolean existsByCompanyIdAndDate(Long companyId, LocalDate date);
    Optional<Holiday> findByIdAndIsDeletedFalse(Long id);
    List<Holiday> findAllByIsDeletedFalse();
}