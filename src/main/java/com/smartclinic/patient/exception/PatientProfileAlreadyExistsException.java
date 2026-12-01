package com.smartclinic.patient.exception;

public class PatientProfileAlreadyExistsException extends RuntimeException {
    public PatientProfileAlreadyExistsException() {
        super("Patient profile already exists");
    }
}