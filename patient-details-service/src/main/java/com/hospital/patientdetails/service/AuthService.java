package com.hospital.patientdetails.service;

import com.hospital.patientdetails.dto.AuthRequestDTO;
import com.hospital.patientdetails.dto.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO login(AuthRequestDTO authRequestDTO);

    AuthResponseDTO register(AuthRequestDTO authRequestDTO);
}
