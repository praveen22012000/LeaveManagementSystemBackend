package com.lms.LMS.repositories;

import com.lms.LMS.entities.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmailRepository extends JpaRepository<Email, Long> {
    Optional<Email> findBySentEmail(String sentEmail);
    boolean existsBySentEmail(String sentEmail);
    Optional<Email> findByHostName(String hostName);
}
