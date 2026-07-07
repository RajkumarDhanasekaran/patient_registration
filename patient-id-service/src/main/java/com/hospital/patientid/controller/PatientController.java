package com.hospital.patientid.controller;

import com.hospital.patientid.dto.PatientRequestDTO;
import com.hospital.patientid.dto.PatientResponseDTO;
import com.hospital.patientid.dto.PatientStatusResponseDTO;
import com.hospital.patientid.entity.Patient;
import com.hospital.patientid.repository.PatientRepository;
import com.hospital.patientid.service.PatientService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private static final Logger log = LogManager.getLogger(PatientController.class);

    private final PatientService patientService;
    private final PatientRepository patientRepository;

    public PatientController(PatientService patientService, PatientRepository patientRepository) {
        this.patientService = patientService;
        this.patientRepository = patientRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<PatientResponseDTO> registerPatient(
            @Valid @RequestBody PatientRequestDTO patientRequestDTO) {
        log.info("Received patient registration request");

        PatientResponseDTO response = patientService.registerPatient(patientRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/status/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'NURSE', 'PATIENT') or isAnonymous()")
    public ResponseEntity<PatientStatusResponseDTO> getPatientStatus(
            @PathVariable Long patientId) {
        log.info("Received patient status request for ID: {}", patientId);

        PatientStatusResponseDTO response = patientService.getPatientStatus(patientId);
        return ResponseEntity.ok(response);
    }

    /**
     * Get all patients (ADMIN and DOCTOR only)
     */
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<Patient>> getAllPatients() {
        log.info("Fetching all patients");
        List<Patient> patients = patientRepository.findAll();
        return ResponseEntity.ok(patients);
    }

    /**
     * Delete patient (ADMIN only)
     */
    @DeleteMapping("/delete/{patientId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> deletePatient(@PathVariable Long patientId) {
        log.info("Admin deleting patient ID: {}", patientId);

        patientRepository.deleteById(patientId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Patient deleted successfully");
        response.put("patientId", patientId.toString());

        return ResponseEntity.ok(response);
    }
}
