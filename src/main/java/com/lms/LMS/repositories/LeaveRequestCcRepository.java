package com.lms.LMS.repositories;

import com.lms.LMS.entities.LeaveRequestCc;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRequestCcRepository extends JpaRepository<LeaveRequestCc, Long>
{
    List<LeaveRequestCc> findByLeaveRequestId(Long leaveRequestId);

    void deleteByLeaveRequestId(Long leaveRequestId);
}
