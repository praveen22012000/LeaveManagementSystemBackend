package com.lms.LMS.repositories;

import com.lms.LMS.entities.Department;
import com.lms.LMS.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
