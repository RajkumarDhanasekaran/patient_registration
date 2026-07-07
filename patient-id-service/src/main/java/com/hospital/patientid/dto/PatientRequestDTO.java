package com.hospital.patientid.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {

    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Address is mandatory")
    @Size(min = 5, max = 500, message = "Address must be between 5 and 500 characters")
    private String address;

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Phone number must be between 10 and 15 digits")
    private String phoneNumber;

    public PatientRequestDTO() {
    }

    public PatientRequestDTO(String name, String address, String phoneNumber) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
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

    public static PatientRequestDTOBuilder builder() {
        return new PatientRequestDTOBuilder();
    }

    public static class PatientRequestDTOBuilder {
        private String name;
        private String address;
        private String phoneNumber;

        PatientRequestDTOBuilder() {
        }

        public PatientRequestDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PatientRequestDTOBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PatientRequestDTOBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public PatientRequestDTO build() {
            return new PatientRequestDTO(name, address, phoneNumber);
        }
    }
}
