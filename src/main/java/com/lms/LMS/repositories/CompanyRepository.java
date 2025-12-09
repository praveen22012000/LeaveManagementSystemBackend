package com.lms.LMS.repositories;

import com.lms.LMS.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByName(String name);
    Optional<Company> findByPhoneNumber(Integer phoneNumber);
    boolean existsByEmail(String email);

}
