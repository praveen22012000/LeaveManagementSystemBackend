package com.lms.LMS.repositories;

import com.lms.LMS.entities.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
    List<Employee>findByCompanyId(Long companyId);
    List<Employee>findByDepartmentId(Long departmentId);
    List<Employee>findByDesignationId(Long designationId);
    List<Employee>findByRoleId(Long roleId);
    List<Employee>findByCompanyIdAndDepartmentIdAndRoleId(Long companyId, Long departmentId, Long designationId,Long roleId);

    // Paginated
    Page<Employee> findByCompanyId(Long companyId, Pageable pageable);

    // Non-paginated
    List<Employee> findAllByCompanyId(Long companyId);
    Page<Employee> findByCompanyIdAndDepartmentIdAndRoleId(Long companyId, Long departmentId, Long designationId, Long roleId, Pageable pageable);
}
