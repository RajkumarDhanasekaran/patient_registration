package com.hospital.patientdetails.service;

import com.hospital.patientdetails.dto.PatientDetailsRequestDTO;
import com.hospital.patientdetails.dto.PatientDetailsResponseDTO;

public interface PatientDetailsService {

    PatientDetailsResponseDTO savePatientDetails(PatientDetailsRequestDTO patientDetailsRequestDTO);
}
