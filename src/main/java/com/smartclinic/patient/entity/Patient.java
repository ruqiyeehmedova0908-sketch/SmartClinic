package com.smartclinic.patient.entity;

import com.smartclinic.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private LocalDate birthDate;

    @Column(nullable = false, length = 20)
    private String phone;

    public Patient(User user, LocalDate birthDate, String phone) {
        this.user = user;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    public void updateProfile(LocalDate birthDate, String phone) {
        this.birthDate = birthDate;
        this.phone = phone;
    }
}