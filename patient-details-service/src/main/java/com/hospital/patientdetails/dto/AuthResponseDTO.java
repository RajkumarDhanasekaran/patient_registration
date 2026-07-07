package com.hospital.patientdetails.dto;

public class AuthResponseDTO {

    private String token;
    private String type = "Bearer";
    private String username;
    private String message;

    public AuthResponseDTO() {
    }

    public AuthResponseDTO(String token, String type, String username, String message) {
        this.token = token;
        this.type = type;
        this.username = username;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static AuthResponseDTOBuilder builder() {
        return new AuthResponseDTOBuilder();
    }

    public static class AuthResponseDTOBuilder {
        private String token;
        private String type = "Bearer";
        private String username;
        private String message;

        AuthResponseDTOBuilder() {
        }

        public AuthResponseDTOBuilder token(String token) {
            this.token = token;
            return this;
        }

        public AuthResponseDTOBuilder type(String type) {
            this.type = type;
            return this;
        }

        public AuthResponseDTOBuilder username(String username) {
            this.username = username;
            return this;
        }

        public AuthResponseDTOBuilder message(String message) {
            this.message = message;
            return this;
        }

        public AuthResponseDTO build() {
            return new AuthResponseDTO(token, type, username, message);
        }
    }
}
