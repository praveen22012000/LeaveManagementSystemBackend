package com.lms.LMS.entities;

import com.lms.LMS.utils.DateAudit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "company_privilege", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "company_id", "privilege_id" }, name = "unique_company_privilege")
})
public class CompanyPrivilege extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne
    @JoinColumn(name = "privilege_id", nullable = false)
    private Privilege privilege;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
