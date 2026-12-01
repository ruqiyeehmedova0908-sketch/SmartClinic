package com.smartclinic.patient.dto.response;

import java.time.LocalDate;

public record PatientResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate,
        String phone
) {
}