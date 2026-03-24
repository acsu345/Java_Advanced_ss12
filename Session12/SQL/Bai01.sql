create database HospitalDB;
use HospitalDB;
CREATE TABLE doctors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    doctor_code VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
INSERT INTO doctors (doctor_code, password) VALUES
('DOC001', '123456'),
('DOC002', 'abcdef'),
('ADMIN01', 'admin123');