package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveNotificationConfig;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LeaveNotificationConfigRepository extends JpaRepository<LeaveNotificationConfig, Long>
{
    Optional<LeaveNotificationConfig> findByCompanyIdAndIsActiveTrue(Long companyId);

    Page<LeaveNotificationConfig> findByIsActiveTrue(Pageable pageable);

    Optional<LeaveNotificationConfig> findByIdAndIsActiveTrue(Long id);
}
