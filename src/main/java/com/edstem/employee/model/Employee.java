package com.edstem.employee.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="employee_name",nullable = false)
    private String name;

    @Column(name="employee_email",nullable = false)
    private String email;

    @Column(name="salary",nullable = false)
    private double salary;

    @Column(name="security_code",nullable = false)
    private String securityCode;

}
