package com.lms.LMS.entities;

import com.lms.LMS.utils.DateAudit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Token extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;
    private String tokenType;
    private LocalDateTime expireAt;
    private LocalDateTime revokeAt;

    private boolean is_revoked = false;

    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;
}
