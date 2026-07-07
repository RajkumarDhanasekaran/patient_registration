package com.hospital.patientid.service;

import com.hospital.patientid.dto.PatientRequestDTO;
import com.hospital.patientid.dto.PatientResponseDTO;
import com.hospital.patientid.dto.PatientStatusResponseDTO;

public interface PatientService {

    PatientResponseDTO registerPatient(PatientRequestDTO patientRequestDTO);

    PatientStatusResponseDTO getPatientStatus(Long patientId);
}
