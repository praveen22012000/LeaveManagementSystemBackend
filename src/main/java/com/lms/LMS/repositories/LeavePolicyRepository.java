package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeavePolicy;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeavePolicyRepository extends JpaRepository<LeavePolicy, Long> {
    Optional<LeavePolicy> findByIdAndIsDeletedFalse(Long id);
    Page<LeavePolicy> findByIsDeletedFalse(Pageable pageable);
    //
    // Optional<Object> findByLeaveTypeId(@NotNull(message =
    // ValidationMessage.LEAVE_TYPE_ID_REQUIRED) Long leaveTypeId);
}
