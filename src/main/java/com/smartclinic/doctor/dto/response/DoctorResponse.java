package com.smartclinic.doctor.dto.response;

public record DoctorResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String specialty,
        int experienceYears
) {
}