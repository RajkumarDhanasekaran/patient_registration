package com.hospital.patientid.util;

import com.hospital.patientid.dto.PatientRequestDTO;
import com.hospital.patientid.dto.PatientResponseDTO;
import com.hospital.patientid.entity.Patient;

public class PatientMapper {

    private PatientMapper() {
        // Private constructor to prevent instantiation
    }

    public static Patient toEntity(PatientRequestDTO dto) {
        return Patient.builder()
                .name(dto.getName())
                .address(dto.getAddress())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }

    public static PatientResponseDTO toResponseDTO(Patient patient) {
        return PatientResponseDTO.builder()
                .patientId(patient.getId())
                .name(patient.getName())
                .address(patient.getAddress())
                .phoneNumber(patient.getPhoneNumber())
                .status(patient.getStatus())
                .build();
    }
}
