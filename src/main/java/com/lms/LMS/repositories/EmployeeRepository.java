package com.lms.LMS.repositories;

import com.lms.LMS.entities.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

        @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.role WHERE e.email = :email")
        Optional<Employee> findByEmail(@Param("email") String email);

        @Query("SELECT e FROM Employee e JOIN e.role r WHERE r.name = :roleName AND e.company.id = :companyId")
        List<Employee> findByRoleNameAndCompanyId(@Param("roleName") String roleName,
                        @Param("companyId") Long companyId);

        boolean existsByEmail(String email);

        List<Employee> findByCompanyId(Long companyId);

        List<Employee> findByDepartmentId(Long departmentId);

        List<Employee> findByDesignationId(Long designationId);

        List<Employee> findByRoleId(Long roleId);

        List<Employee> findByCompanyIdAndDepartmentIdAndDesignationIdAndRoleId(Long companyId, Long departmentId,
                        Long designationId,
                        Long roleId);

        // Paginated
        Page<Employee> findByCompanyId(Long companyId, Pageable pageable);

        // Non-paginated
        List<Employee> findAllByCompanyId(Long companyId);

        List<Employee> findDistinctByCompanyIdAndRoleIdIn(Long companyId, List<Long> roleIds);

        Page<Employee> findByCompanyIdAndDepartmentIdAndDesignationIdAndRoleId(Long companyId, Long departmentId,
                        Long designationId, Long roleId, Pageable pageable);
    boolean existsByDepartment_Id(Long departmentId);



}
