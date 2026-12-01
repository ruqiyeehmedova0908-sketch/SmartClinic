package com.smartclinic.specialty.repository;

import com.smartclinic.specialty.entity.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpecialtyRepository extends JpaRepository<Specialty, Long> {
}