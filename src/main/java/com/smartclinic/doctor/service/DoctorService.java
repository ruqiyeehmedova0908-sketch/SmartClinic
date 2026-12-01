package com.smartclinic.doctor.service;

import com.smartclinic.doctor.dto.request.CreateDoctorRequest;
import com.smartclinic.doctor.dto.response.DoctorResponse;

import java.util.List;

public interface DoctorService {

    DoctorResponse createDoctor(CreateDoctorRequest request);

    List<DoctorResponse> getAllDoctors();

    DoctorResponse getDoctorById(Long id);
}