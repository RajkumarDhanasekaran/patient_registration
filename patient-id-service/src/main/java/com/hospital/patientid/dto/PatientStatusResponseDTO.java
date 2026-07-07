package com.hospital.patientid.dto;

public class PatientStatusResponseDTO {

    private Long patientId;
    private String status;
    private String message;

    public PatientStatusResponseDTO() {
    }

    public PatientStatusResponseDTO(Long patientId, String status, String message) {
        this.patientId = patientId;
        this.status = status;
        this.message = message;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static PatientStatusResponseDTOBuilder builder() {
        return new PatientStatusResponseDTOBuilder();
    }

    public static class PatientStatusResponseDTOBuilder {
        private Long patientId;
        private String status;
        private String message;

        PatientStatusResponseDTOBuilder() {
        }

        public PatientStatusResponseDTOBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public PatientStatusResponseDTOBuilder status(String status) {
            this.status = status;
            return this;
        }

        public PatientStatusResponseDTOBuilder message(String message) {
            this.message = message;
            return this;
        }

        public PatientStatusResponseDTO build() {
            return new PatientStatusResponseDTO(patientId, status, message);
        }
    }
}
