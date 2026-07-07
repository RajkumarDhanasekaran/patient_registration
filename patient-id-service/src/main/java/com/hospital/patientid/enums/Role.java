package com.hospital.patientid.enums;

public enum Role {
    ADMIN,      // Full system access
    DOCTOR,     // View and update patient records, manage appointments
    NURSE,      // View patient records, update basic details
    PATIENT     // View own records only
}
