package com.hospital.patientdetails.controller;

import com.hospital.patientdetails.dto.PatientDetailsRequestDTO;
import com.hospital.patientdetails.dto.PatientDetailsResponseDTO;
import com.hospital.patientdetails.service.PatientDetailsService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientDetailsController {

    private static final Logger log = LogManager.getLogger(PatientDetailsController.class);

    private final PatientDetailsService patientDetailsService;

    public PatientDetailsController(PatientDetailsService patientDetailsService) {
        this.patientDetailsService = patientDetailsService;
    }

    @PostMapping
    public ResponseEntity<PatientDetailsResponseDTO> savePatientDetails(
            @Valid @RequestBody PatientDetailsRequestDTO patientDetailsRequestDTO) {
        log.info("Received request to save patient details");

        PatientDetailsResponseDTO response = patientDetailsService.savePatientDetails(patientDetailsRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
