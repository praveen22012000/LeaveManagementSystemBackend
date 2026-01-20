package com.lms.LMS.repositories;

import com.lms.LMS.entities.CompanyPrivilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyPrivilegeRepository extends JpaRepository<CompanyPrivilege, Long> {
    List<CompanyPrivilege> findByCompanyIdAndIsActive(Long companyId, Boolean isActive);

    Optional<CompanyPrivilege> findByCompanyIdAndPrivilegeId(Long companyId, Long privilegeId);

    @Query("SELECT cp FROM CompanyPrivilege cp WHERE cp.company.id = :companyId AND cp.privilege.code = :privilegeCode AND cp.isActive = true")
    Optional<CompanyPrivilege> findByCompanyIdAndPrivilegeCode(@Param("companyId") Long companyId,
                                                               @Param("privilegeCode") String privilegeCode);

    void deleteByCompanyIdAndPrivilegeId(Long companyId, Long privilegeId);
}
