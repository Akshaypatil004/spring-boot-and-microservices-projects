package com.akshay.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="jpa_job_seeker_tab")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class JobSeeker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30, nullable = false)
    @NonNull
    private String name;

    @Column(length = 50,nullable = false)
    @NonNull
    @Transient
    private String qualification;

    @Column(length = 255)
    @NonNull
    private String address;

    @Column(name="expected_salary",nullable = false)
    @NonNull
    private Double expectedSalary;

    @Column(length = 50,nullable = false)
    @NonNull
    private String email;

    @Column(length = 50)
    private String location;
}
