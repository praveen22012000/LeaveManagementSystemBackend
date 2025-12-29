package com.lms.LMS.entities;

import com.lms.LMS.utils.DateAudit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "leave_notification_config", uniqueConstraints = {
        @UniqueConstraint(columnNames = "company_id", name = "unique_company_config")
})
public class LeaveNotificationConfig extends DateAudit
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne
    @JoinColumn(name = "to_role_id", nullable = false)
    private Role toRole;

    @OneToMany(mappedBy = "config", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<LeaveNotificationConfigCc> ccRoles = new ArrayList<>();

    @Column(name = "is_active")
    private Boolean isActive = true;
}
