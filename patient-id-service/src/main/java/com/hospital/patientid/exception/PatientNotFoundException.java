package com.hospital.patientid.exception;

public class PatientNotFoundException extends CustomException {

    public PatientNotFoundException(String message) {
        super(message, "PATIENT_NOT_FOUND");
    }
}
