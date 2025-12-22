package com.lms.LMS.repositories;

import com.lms.LMS.entities.Designation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesignationRepository extends JpaRepository<Designation, Long> {
    boolean existsByNameAndDepartmentIdAndIdNot(String name,Long departmentId, Long id);
}
