package com.lms.LMS.repositories;

import com.lms.LMS.entities.Company;
import com.lms.LMS.entities.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {
    boolean existsByCompanyAndDate(Company company, LocalDate date);
}
