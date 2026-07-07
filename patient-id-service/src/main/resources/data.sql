-- Insert default users with different roles
-- Password for all users: "password123" (BCrypt encoded)
-- You can generate BCrypt hash using: https://bcrypt-generator.com/

-- Using MERGE for H2 database compatibility (equivalent to INSERT ... ON CONFLICT)
MERGE INTO users (username, password, role) KEY(username) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IYPjhqZZtjHODPLqBp9a/zGFr7IWCK', 'ADMIN');

MERGE INTO users (username, password, role) KEY(username) VALUES
('doctor1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IYPjhqZZtjHODPLqBp9a/zGFr7IWCK', 'DOCTOR');

MERGE INTO users (username, password, role) KEY(username) VALUES
('nurse1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IYPjhqZZtjHODPLqBp9a/zGFr7IWCK', 'NURSE');

MERGE INTO users (username, password, role) KEY(username) VALUES
('patient1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IYPjhqZZtjHODPLqBp9a/zGFr7IWCK', 'PATIENT');
