package com.hospital.patientdetails.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient_details", indexes = {
    @Index(name = "idx_patient_id", columnList = "patient_id"),
    @Index(name = "idx_phone_number", columnList = "phone_number")
})
public class PatientDetails {

    @Id
    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "address", nullable = false, length = 500)
    private String address;

    @Column(name = "phone_number", nullable = false, length = 15)
    private String phoneNumber;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public PatientDetails() {
    }

    public PatientDetails(Long patientId, String name, String address, String phoneNumber, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.patientId = patientId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public static PatientDetailsBuilder builder() {
        return new PatientDetailsBuilder();
    }

    public static class PatientDetailsBuilder {
        private Long patientId;
        private String name;
        private String address;
        private String phoneNumber;
        private LocalDateTime createdAt = LocalDateTime.now();
        private LocalDateTime updatedAt;

        PatientDetailsBuilder() {
        }

        public PatientDetailsBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public PatientDetailsBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PatientDetailsBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PatientDetailsBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public PatientDetailsBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public PatientDetailsBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public PatientDetails build() {
            return new PatientDetails(patientId, name, address, phoneNumber, createdAt, updatedAt);
        }
    }
}
