package com.hospital.patientdetails.exception;

public class PatientAlreadyExistsException extends CustomException {

    public PatientAlreadyExistsException(String message) {
        super(message, "PATIENT_ALREADY_EXISTS");
    }
}
