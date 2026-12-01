package com.smartclinic.patient.service;

import com.smartclinic.patient.dto.request.CreatePatientRequest;
import com.smartclinic.patient.dto.response.PatientResponse;

public interface PatientService {

    PatientResponse createProfile(String email, CreatePatientRequest request);
}