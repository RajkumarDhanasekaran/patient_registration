package com.hospital.patientid.service.impl;

import com.hospital.patientid.dto.AuthRequestDTO;
import com.hospital.patientid.dto.AuthResponseDTO;
import com.hospital.patientid.entity.User;
import com.hospital.patientid.enums.Role;
import com.hospital.patientid.exception.CustomException;
import com.hospital.patientid.repository.UserRepository;
import com.hospital.patientid.security.JwtUtil;
import com.hospital.patientid.service.AuthService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LogManager.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    public AuthServiceImpl(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil,
                          AuthenticationManager authenticationManager,
                          UserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public AuthResponseDTO login(AuthRequestDTO authRequestDTO) {
        log.info("Login attempt for username: {}", authRequestDTO.getUsername());

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequestDTO.getUsername(),
                            authRequestDTO.getPassword()
                    )
            );

            UserDetails userDetails = userDetailsService.loadUserByUsername(authRequestDTO.getUsername());
            String token = jwtUtil.generateToken(userDetails);

            // Get user role
            User user = userRepository.findByUsername(authRequestDTO.getUsername())
                    .orElseThrow(() -> new CustomException("User not found", "USER_NOT_FOUND"));

            log.info("User logged in successfully: {}", authRequestDTO.getUsername());

            return AuthResponseDTO.builder()
                    .token(token)
                    .type("Bearer")
                    .username(authRequestDTO.getUsername())
                    .role(user.getRole().toString())
                    .message("Login successful")
                    .build();

        } catch (Exception ex) {
            log.error("Login failed for username: {}", authRequestDTO.getUsername(), ex);
            throw new CustomException("Invalid username or password", "AUTH_ERROR");
        }
    }

    @Override
    public AuthResponseDTO register(AuthRequestDTO authRequestDTO) {
        log.info("Registration attempt for username: {}", authRequestDTO.getUsername());

        if (userRepository.findByUsername(authRequestDTO.getUsername()).isPresent()) {
            log.error("Username already exists: {}", authRequestDTO.getUsername());
            throw new CustomException("Username already exists", "USER_EXISTS");
        }

        User user = User.builder()
                .username(authRequestDTO.getUsername())
                .password(passwordEncoder.encode(authRequestDTO.getPassword()))
                .role(Role.PATIENT)  // Default role is PATIENT
                .build();

        userRepository.save(user);
        log.info("User registered successfully: {}", authRequestDTO.getUsername());

        return AuthResponseDTO.builder()
                .username(authRequestDTO.getUsername())
                .role(Role.PATIENT.toString())
                .message("Registration successful. Please login.")
                .build();
    }
}
