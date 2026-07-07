package com.hospital.patientdetails.service.impl;

import com.hospital.patientdetails.dto.PatientDetailsRequestDTO;
import com.hospital.patientdetails.dto.PatientDetailsResponseDTO;
import com.hospital.patientdetails.entity.PatientDetails;
import com.hospital.patientdetails.exception.CustomException;
import com.hospital.patientdetails.exception.PatientAlreadyExistsException;
import com.hospital.patientdetails.repository.PatientDetailsRepository;
import com.hospital.patientdetails.service.PatientDetailsService;
import com.hospital.patientdetails.util.PatientDetailsMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientDetailsServiceImpl implements PatientDetailsService {

    private static final Logger log = LogManager.getLogger(PatientDetailsServiceImpl.class);

    private final PatientDetailsRepository patientDetailsRepository;

    public PatientDetailsServiceImpl(PatientDetailsRepository patientDetailsRepository) {
        this.patientDetailsRepository = patientDetailsRepository;
    }

    @Override
    @Transactional
    public PatientDetailsResponseDTO savePatientDetails(PatientDetailsRequestDTO patientDetailsRequestDTO) {
        log.info("Saving patient details for patient ID: {}", patientDetailsRequestDTO.getPatientId());

        try {
            // Check if patient already exists
            if (patientDetailsRepository.existsById(patientDetailsRequestDTO.getPatientId())) {
                log.warn("Patient already exists with ID: {}", patientDetailsRequestDTO.getPatientId());
                throw new PatientAlreadyExistsException(
                    "Patient already exists with ID: " + patientDetailsRequestDTO.getPatientId());
            }

            // Map DTO to Entity
            PatientDetails patientDetails = PatientDetailsMapper.toEntity(patientDetailsRequestDTO);

            // Save to database
            PatientDetails savedPatient = patientDetailsRepository.save(patientDetails);
            log.info("Patient details saved successfully for ID: {}", savedPatient.getPatientId());

            // Return response
            PatientDetailsResponseDTO response = PatientDetailsMapper.toResponseDTO(savedPatient);
            response.setMessage("Patient details saved successfully");

            return response;

        } catch (PatientAlreadyExistsException ex) {
            throw ex;
        } catch (Exception ex) {
            log.error("Error saving patient details: {}", ex.getMessage(), ex);
            throw new CustomException("Failed to save patient details", "SAVE_ERROR");
        }
    }
}
