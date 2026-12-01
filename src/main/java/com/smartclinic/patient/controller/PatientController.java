package com.smartclinic.patient.controller;

import com.smartclinic.patient.dto.request.CreatePatientRequest;
import com.smartclinic.patient.dto.response.PatientResponse;
import com.smartclinic.patient.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/me")
    public ResponseEntity<PatientResponse> createProfile(
            Authentication authentication,
            @Valid @RequestBody CreatePatientRequest request
    ) {
        PatientResponse response = patientService.createProfile(authentication.getName(), request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}