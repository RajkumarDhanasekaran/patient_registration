package com.hospital.patientdetails.dto;

public class PatientDetailsResponseDTO {

    private Long patientId;
    private String name;
    private String address;
    private String phoneNumber;
    private String message;

    public PatientDetailsResponseDTO() {
    }

    public PatientDetailsResponseDTO(Long patientId, String name, String address, String phoneNumber, String message) {
        this.patientId = patientId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static PatientDetailsResponseDTOBuilder builder() {
        return new PatientDetailsResponseDTOBuilder();
    }

    public static class PatientDetailsResponseDTOBuilder {
        private Long patientId;
        private String name;
        private String address;
        private String phoneNumber;
        private String message;

        PatientDetailsResponseDTOBuilder() {
        }

        public PatientDetailsResponseDTOBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public PatientDetailsResponseDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PatientDetailsResponseDTOBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PatientDetailsResponseDTOBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public PatientDetailsResponseDTOBuilder message(String message) {
            this.message = message;
            return this;
        }

        public PatientDetailsResponseDTO build() {
            return new PatientDetailsResponseDTO(patientId, name, address, phoneNumber, message);
        }
    }
}
