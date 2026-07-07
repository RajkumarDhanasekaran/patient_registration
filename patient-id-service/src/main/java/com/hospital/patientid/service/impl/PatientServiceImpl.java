package com.hospital.patientid.service.impl;

import com.hospital.patientid.dto.PatientRequestDTO;
import com.hospital.patientid.dto.PatientResponseDTO;
import com.hospital.patientid.dto.PatientStatusResponseDTO;
import com.hospital.patientid.entity.Patient;
import com.hospital.patientid.exception.CustomException;
import com.hospital.patientid.exception.PatientNotFoundException;
import com.hospital.patientid.repository.PatientRepository;
import com.hospital.patientid.service.PatientService;
import com.hospital.patientid.util.PatientMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class PatientServiceImpl implements PatientService {

    private static final Logger log = LogManager.getLogger(PatientServiceImpl.class);

    private final PatientRepository patientRepository;
    private final RestTemplate restTemplate;

    @Value("${microservice.patient-details-service.url}")
    private String patientDetailsServiceUrl;

    public PatientServiceImpl(PatientRepository patientRepository, RestTemplate restTemplate) {
        this.patientRepository = patientRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    @Transactional
    public PatientResponseDTO registerPatient(PatientRequestDTO patientRequestDTO) {
        log.info("Registering patient with phone number: {}", patientRequestDTO.getPhoneNumber());

        try {
            // Create patient entity with status PENDING
            Patient patient = PatientMapper.toEntity(patientRequestDTO);
            patient.setStatus("PENDING");

            // Save patient to generate ID
            Patient savedPatient = patientRepository.save(patient);
            log.info("Patient ID generated: {}", savedPatient.getId());

            // Call Microservice 2 asynchronously to save patient details
            savePatientDetailsAsync(savedPatient);

            // Return response immediately
            return PatientResponseDTO.builder()
                    .patientId(savedPatient.getId())
                    .name(savedPatient.getName())
                    .address(savedPatient.getAddress())
                    .phoneNumber(savedPatient.getPhoneNumber())
                    .status("PENDING")
                    .message("Patient registration initiated. ID: " + savedPatient.getId())
                    .build();

        } catch (Exception ex) {
            log.error("Error registering patient: {}", ex.getMessage(), ex);
            throw new CustomException("Failed to register patient", "REGISTRATION_ERROR");
        }
    }

    @Async("taskExecutor")
    public void savePatientDetailsAsync(Patient patient) {
        log.info("Calling Microservice 2 to save patient details for ID: {}", patient.getId());

        try {
            callMicroservice2WithRetry(patient);

            // Update status to SAVED on success
            patient.setStatus("SAVED");
            patientRepository.save(patient);
            log.info("Patient details saved successfully for ID: {}", patient.getId());

        } catch (Exception ex) {
            log.error("All retry attempts failed for patient ID {}: {}", patient.getId(), ex.getMessage(), ex);
            // Status is already updated to FAILED in the @Recover method
        }
    }

    @Retryable(
        retryFor = {RestClientException.class, Exception.class},
        maxAttempts = 3,
        backoff = @Backoff(
            delay = 2000,        // Initial delay: 2 seconds
            multiplier = 2.0,    // Exponential backoff: 2s, 4s, 8s
            maxDelay = 10000     // Maximum delay: 10 seconds
        )
    )
    public void callMicroservice2WithRetry(Patient patient) {
        log.info("Attempt to call Microservice 2 for patient ID: {}", patient.getId());

        String url = patientDetailsServiceUrl + "/patients";

        // Create a DTO with patient ID for Microservice 2
        PatientDetailsDTO detailsDTO = PatientDetailsDTO.builder()
                .patientId(patient.getId())
                .name(patient.getName())
                .address(patient.getAddress())
                .phoneNumber(patient.getPhoneNumber())
                .build();

        restTemplate.postForObject(url, detailsDTO, String.class);
        log.info("Successfully sent patient details to Microservice 2 for ID: {}", patient.getId());
    }

    @Recover
    public void recoverFromMicroservice2Failure(Exception ex, Patient patient) {
        log.error("Recovery: All retry attempts exhausted for patient ID {}: {}", patient.getId(), ex.getMessage());

        // Update status to FAILED after all retries
        patient.setStatus("FAILED");
        patientRepository.save(patient);

        log.warn("Patient ID {} marked as FAILED. Manual intervention required.", patient.getId());
    }

    @Override
    public PatientStatusResponseDTO getPatientStatus(Long patientId) {
        log.info("Getting status for patient ID: {}", patientId);

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));

        String message = switch (patient.getStatus()) {
            case "SAVED" -> "Patient successfully registered and details saved";
            case "PENDING" -> "Patient registration in progress";
            case "FAILED" -> "Patient registration failed. Please contact support";
            default -> "Unknown status";
        };

        return PatientStatusResponseDTO.builder()
                .patientId(patient.getId())
                .status(patient.getStatus())
                .message(message)
                .build();
    }

    // Inner DTO for communication with Microservice 2
    private static class PatientDetailsDTO {
        private Long patientId;
        private String name;
        private String address;
        private String phoneNumber;

        public PatientDetailsDTO() {
        }

        public PatientDetailsDTO(Long patientId, String name, String address, String phoneNumber) {
            this.patientId = patientId;
            this.name = name;
            this.address = address;
            this.phoneNumber = phoneNumber;
        }

        public Long getPatientId() {
            return patientId;
        }

        public void setPatientId(Long patientId) {
            this.patientId = patientId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public static PatientDetailsDTOBuilder builder() {
            return new PatientDetailsDTOBuilder();
        }

        public static class PatientDetailsDTOBuilder {
            private Long patientId;
            private String name;
            private String address;
            private String phoneNumber;

            PatientDetailsDTOBuilder() {
            }

            public PatientDetailsDTOBuilder patientId(Long patientId) {
                this.patientId = patientId;
                return this;
            }

            public PatientDetailsDTOBuilder name(String name) {
                this.name = name;
                return this;
            }

            public PatientDetailsDTOBuilder address(String address) {
                this.address = address;
                return this;
            }

            public PatientDetailsDTOBuilder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            public PatientDetailsDTO build() {
                return new PatientDetailsDTO(patientId, name, address, phoneNumber);
            }
        }
    }
}
