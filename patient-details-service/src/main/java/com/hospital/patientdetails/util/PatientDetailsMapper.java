package com.hospital.patientdetails.util;

import com.hospital.patientdetails.dto.PatientDetailsRequestDTO;
import com.hospital.patientdetails.dto.PatientDetailsResponseDTO;
import com.hospital.patientdetails.entity.PatientDetails;

public class PatientDetailsMapper {

    private PatientDetailsMapper() {
        // Private constructor to prevent instantiation
    }

    public static PatientDetails toEntity(PatientDetailsRequestDTO dto) {
        return PatientDetails.builder()
                .patientId(dto.getPatientId())
                .name(dto.getName())
                .address(dto.getAddress())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }

    public static PatientDetailsResponseDTO toResponseDTO(PatientDetails patientDetails) {
        return PatientDetailsResponseDTO.builder()
                .patientId(patientDetails.getPatientId())
                .name(patientDetails.getName())
                .address(patientDetails.getAddress())
                .phoneNumber(patientDetails.getPhoneNumber())
                .build();
    }
}
