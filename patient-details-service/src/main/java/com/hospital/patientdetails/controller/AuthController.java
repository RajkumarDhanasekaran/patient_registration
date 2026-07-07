package com.hospital.patientdetails.controller;

import com.hospital.patientdetails.dto.AuthRequestDTO;
import com.hospital.patientdetails.dto.AuthResponseDTO;
import com.hospital.patientdetails.service.AuthService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LogManager.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO authRequestDTO) {
        log.info("Login request received");

        AuthResponseDTO response = authService.login(authRequestDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody AuthRequestDTO authRequestDTO) {
        log.info("Registration request received");

        AuthResponseDTO response = authService.register(authRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
