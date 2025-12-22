package com.lms.LMS.repositories;

import com.lms.LMS.entities.Designation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Long> {
    boolean existsByDepartmentIdAndName(Long departmentId, String name);

}
