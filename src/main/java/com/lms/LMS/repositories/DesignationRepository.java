package com.lms.LMS.repositories;

import com.lms.LMS.entities.Designation;
import com.lms.LMS.utils.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface DesignationRepository extends JpaRepository<Designation, Long> {
    boolean existsByDepartmentIdAndName(Long departmentId, String name);

    boolean existsByNameAndDepartment_IdAndIdNot(String name, Long departmentId, Long id);
}
