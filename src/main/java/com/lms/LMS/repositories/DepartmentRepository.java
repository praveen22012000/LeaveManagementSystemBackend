package com.lms.LMS.repositories;

import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
