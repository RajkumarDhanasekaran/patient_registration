package com.hospital.patientid.dto;

public class PatientResponseDTO {

    private Long patientId;
    private String name;
    private String address;
    private String phoneNumber;
    private String status;
    private String message;

    public PatientResponseDTO() {
    }

    public PatientResponseDTO(Long patientId, String name, String address, String phoneNumber, String status, String message) {
        this.patientId = patientId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.message = message;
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

    public static PatientResponseDTOBuilder builder() {
        return new PatientResponseDTOBuilder();
    }

    public static class PatientResponseDTOBuilder {
        private Long patientId;
        private String name;
        private String address;
        private String phoneNumber;
        private String status;
        private String message;

        PatientResponseDTOBuilder() {
        }

        public PatientResponseDTOBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public PatientResponseDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PatientResponseDTOBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PatientResponseDTOBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public PatientResponseDTOBuilder status(String status) {
            this.status = status;
            return this;
        }

        public PatientResponseDTOBuilder message(String message) {
            this.message = message;
            return this;
        }

        public PatientResponseDTO build() {
            return new PatientResponseDTO(patientId, name, address, phoneNumber, status, message);
        }
    }
}
