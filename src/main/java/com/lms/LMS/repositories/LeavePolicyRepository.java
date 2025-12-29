package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeavePolicy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeavePolicyRepository extends JpaRepository<LeavePolicy,Long> {
}
