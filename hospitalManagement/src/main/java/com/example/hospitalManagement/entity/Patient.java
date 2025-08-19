package com.example.hospitalManagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@ToString
@Getter
@Setter
@Table(
        name = "patient_table ",
        uniqueConstraints = {
//                @UniqueConstraint(name  = "unique patient email", columnNames = {"email"}),
                @UniqueConstraint( name = "unique patient name and birthdate", columnNames = {"name", "birthdate"})
        },
        indexes = {
                @Index(name = "idx_patient_birthdate",columnList = "birthdate")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_name", nullable = false,length = 40)
    private String name;

    @ToString.Exclude
    @Column(name = "dob" )
    private LocalDate birthdate;

    @Column(unique = true)
    private String email;

    private String gender;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
