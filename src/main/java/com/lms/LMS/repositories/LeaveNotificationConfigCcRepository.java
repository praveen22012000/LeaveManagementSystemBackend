package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveNotificationConfigCc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface LeaveNotificationConfigCcRepository extends JpaRepository<LeaveNotificationConfigCc, Long> {

    @Transactional
    void deleteByConfigId(Long configId);

    /**
     * Find CC configurations for a specific config and requesting role
     * Used to determine CC recipients based on who is requesting leave
     */
    List<LeaveNotificationConfigCc> findByConfigIdAndForRoleId(Long configId, Long forRoleId);
}
