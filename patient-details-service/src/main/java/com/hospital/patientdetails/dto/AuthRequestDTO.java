package com.hospital.patientdetails.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthRequestDTO {

    @NotBlank(message = "Username is mandatory")
    private String username;

    @NotBlank(message = "Password is mandatory")
    private String password;

    public AuthRequestDTO() {
    }

    public AuthRequestDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static AuthRequestDTOBuilder builder() {
        return new AuthRequestDTOBuilder();
    }

    public static class AuthRequestDTOBuilder {
        private String username;
        private String password;

        AuthRequestDTOBuilder() {
        }

        public AuthRequestDTOBuilder username(String username) {
            this.username = username;
            return this;
        }

        public AuthRequestDTOBuilder password(String password) {
            this.password = password;
            return this;
        }

        public AuthRequestDTO build() {
            return new AuthRequestDTO(username, password);
        }
    }
}
