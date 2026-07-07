package com.hospital.patientid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class PatientIdServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientIdServiceApplication.class, args);
    }
}
