package com.lms.LMS.repositories;

import com.lms.LMS.entities.CompanyWeeklyOff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyWeeklyOffRepository extends JpaRepository<CompanyWeeklyOff, Long>
{
    List<CompanyWeeklyOff> findByCompanyId(Long companyId);

    List<CompanyWeeklyOff> findByCompanyIdAndYear(Long companyId, Integer year);

    Optional<CompanyWeeklyOff> findByCompanyIdAndDayOfWeek(Long companyId, DayOfWeek dayOfWeek);

    Optional<CompanyWeeklyOff> findByCompanyIdAndDayOfWeekAndYear(Long companyId, DayOfWeek dayOfWeek, Integer year);
}
