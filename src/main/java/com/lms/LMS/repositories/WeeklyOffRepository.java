package com.lms.LMS.repositories;

import com.lms.LMS.entities.WeeklyOff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeeklyOffRepository extends JpaRepository<WeeklyOff,Long> {
}
