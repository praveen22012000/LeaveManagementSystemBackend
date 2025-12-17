package com.lms.LMS.repositories;

import com.lms.LMS.entities.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByNameIgnoreCaseAndCompany_Id(String name, Long companyId);
    boolean existsByNameAndCompany_IdAndIdNot(String name, Long companyId, Long id);
    Page<Department> findByCompanyId(Long companyId, Pageable pageable);
}

