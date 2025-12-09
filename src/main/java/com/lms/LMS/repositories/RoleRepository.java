package com.lms.LMS.repositories;

import com.lms.LMS.entities.Employee;
import com.lms.LMS.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}
