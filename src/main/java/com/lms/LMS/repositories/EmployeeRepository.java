package com.lms.LMS.repositories;

import com.lms.LMS.entities.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findByCompanyIdAndDepartmentIdAndRoleId(Long companyId, Long departmentId, Long designationId, Long roleId, Pageable pageable);
}
