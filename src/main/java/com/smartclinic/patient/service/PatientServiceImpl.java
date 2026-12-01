package com.smartclinic.patient.service;

import com.smartclinic.patient.dto.request.CreatePatientRequest;
import com.smartclinic.patient.dto.response.PatientResponse;
import com.smartclinic.patient.entity.Patient;
import com.smartclinic.patient.exception.PatientProfileAlreadyExistsException;
import com.smartclinic.patient.repository.PatientRepository;
import com.smartclinic.user.entity.User;
import com.smartclinic.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Override
    public PatientResponse createProfile(String email, CreatePatientRequest request) {

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow();

        if (patientRepository.existsByUserId(user.getId())) {
            throw new PatientProfileAlreadyExistsException();
        }

        Patient patient = new Patient(user, request.birthDate(), request.phone().trim());
        Patient saved = patientRepository.save(patient);

        return new PatientResponse(
                saved.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                saved.getBirthDate(),
                saved.getPhone()
        );
    }
}