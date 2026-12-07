package com.akshay.entity;

import java.security.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "jpa_docter")
@Getter 
@Setter 
@RequiredArgsConstructor 
@NoArgsConstructor 
@AllArgsConstructor 
public class Doctor {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "docter_id")
    private Integer docoterId;

    @Column(name="docter_name",length = 50, nullable = false)
    @NonNull 
    private String docterName;

    @Column(name="specialization",nullable = false)
    @NonNull 
    private String specialization;

    @Column(name="income",nullable = false)
    @NonNull 
    private Double income;
}
