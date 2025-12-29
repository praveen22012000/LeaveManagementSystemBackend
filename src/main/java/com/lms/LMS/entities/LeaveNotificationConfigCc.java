package com.lms.LMS.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.lms.LMS.utils.DateAudit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "leave_notification_config_cc")
public class LeaveNotificationConfigCc extends DateAudit
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "config_id", nullable = false)
    @JsonIgnore
    private LeaveNotificationConfig config;

    @ManyToOne
    @JoinColumn(name = "for_role_id", nullable = false)
    private Role forRole; // The role that, when taking leave, triggers this CC configuration

    @ManyToOne
    @JoinColumn(name = "cc_role_id", nullable = false)
    private Role ccRole; // The role that will receive CC emails
}

