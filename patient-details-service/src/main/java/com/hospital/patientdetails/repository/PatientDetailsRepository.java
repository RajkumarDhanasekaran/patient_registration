package com.hospital.patientdetails.repository;

import com.hospital.patientdetails.entity.PatientDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientDetailsRepository extends JpaRepository<PatientDetails, Long> {

    Optional<PatientDetails> findByPhoneNumber(String phoneNumber);
}
