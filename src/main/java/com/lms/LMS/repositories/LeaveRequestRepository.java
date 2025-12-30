package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    Optional<LeaveRequest> findByIdAndIsDeletedFalse(Long id);

    // Paginated - find all non-deleted leave requests
    Page<LeaveRequest> findByIsDeletedFalse(Pageable pageable);

    // Non-paginated - find all non-deleted leave requests
    List<LeaveRequest> findByIsDeletedFalse();
}
