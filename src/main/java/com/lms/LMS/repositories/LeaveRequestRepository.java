package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveRequest;
import com.lms.LMS.enums.LeaveStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    Optional<LeaveRequest> findByIdAndIsDeletedFalse(Long id);

    // Paginated - find all non-deleted leave requests
    Page<LeaveRequest> findByIsDeletedFalse(Pageable pageable);

    // Non-paginated - find all non-deleted leave requests
    List<LeaveRequest> findByIsDeletedFalse();

    @Query("SELECT DISTINCT lr FROM LeaveRequest lr LEFT JOIN lr.ccEmails cc WHERE (lr.toEmail.id = :userId OR cc.employee.id = :userId) AND lr.status = 'PENDING'")
    List<LeaveRequest> findPendingRequestsForApprover(@Param("userId") Long userId);

    List<LeaveRequest> findByStartDateBetweenAndEmployee_Department_Id(LocalDate startOfYear, LocalDate endOfYear, Long departmentId);

    long countByStatusAndIsDeletedFalse(LeaveStatus status);

    //  TOTAL leave taken (sum of leaveDuration)
    @Query("""
        SELECT COALESCE(SUM(lr.leaveDuration), 0)
        FROM LeaveRequest lr
        WHERE lr.status = :status
        AND lr.isDeleted = false
    """)
    Long sumLeaveDurationByStatus(@Param("status") LeaveStatus status);
}
