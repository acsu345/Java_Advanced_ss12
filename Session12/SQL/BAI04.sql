USE HospitalDB;

CREATE TABLE blood_tests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    hemoglobin DOUBLE,
    white_blood_cells DOUBLE,
    platelets DOUBLE
);