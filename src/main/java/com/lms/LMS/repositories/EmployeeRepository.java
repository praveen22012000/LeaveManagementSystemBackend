package com.lms.LMS.repositories;

import com.lms.LMS.entities.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Paginated
    Page<Employee> findByCompanyId(Long companyId, Pageable pageable);

    // Non-paginated
    List<Employee> findAllByCompanyId(Long companyId);
}
