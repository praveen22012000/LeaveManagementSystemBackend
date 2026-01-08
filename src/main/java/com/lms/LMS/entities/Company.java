package com.lms.LMS.entities;

import com.lms.LMS.utils.DateAudit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Company extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String email;
    private Integer phoneNumber;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Department> department;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Employee> employee;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Holiday> holiday;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<WeeklyOff> weeklyOff;
}
