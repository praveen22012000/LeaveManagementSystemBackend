package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveTypeRepository extends JpaRepository<LeaveType, Long> {
    boolean existsByLeaveType(String leaveType);

    boolean existsByNormalizedLeaveType(String normalizedLeaveType);
}