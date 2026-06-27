package com.example.appointmentservice.exception;

public class PatientServiceException extends RuntimeException {
    public PatientServiceException(String message) {
        super(message);
    }
}
