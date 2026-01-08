package com.lms.LMS.repositories;

import com.lms.LMS.entities.EmployeeLeaveAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeLeaveAllocationRepository extends JpaRepository<EmployeeLeaveAllocation, Long> {
    Optional<EmployeeLeaveAllocation> findByEmployeeIdAndLeaveTypeIdAndYear(Long employeeId, Long leaveTypeId,
                                                                            Integer year);

    List<EmployeeLeaveAllocation> findByEmployeeIdAndYear(Long employeeId, Integer year);

    List<EmployeeLeaveAllocation> findByYear(Integer year);
}

