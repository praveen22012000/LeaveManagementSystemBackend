package com.lms.LMS.repositories;

import com.lms.LMS.entities.Designation;
import com.lms.LMS.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesignationRepository extends JpaRepository<Designation, Long> {
}
