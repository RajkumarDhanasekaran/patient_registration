package com.hospital.patientid.service;

import com.hospital.patientid.dto.AuthRequestDTO;
import com.hospital.patientid.dto.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO login(AuthRequestDTO authRequestDTO);

    AuthResponseDTO register(AuthRequestDTO authRequestDTO);
}
