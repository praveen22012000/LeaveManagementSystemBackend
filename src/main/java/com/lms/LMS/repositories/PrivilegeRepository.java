package com.lms.LMS.repositories;

import com.lms.LMS.entities.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {
    Optional<Privilege> findByCode(String code);

    List<Privilege> findByCategory(String category);
}
