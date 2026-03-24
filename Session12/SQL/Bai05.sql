USE HospitalDB;
CREATE TABLE patients (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    department VARCHAR(100),
    disease VARCHAR(255),
    admission_days INT
);

DELIMITER //

CREATE PROCEDURE CALCULATE_DISCHARGE_FEE(
    IN p_id INT,
    OUT total_fee DECIMAL(12,2)
)
BEGIN
    DECLARE days INT;

    SELECT admission_days INTO days
    FROM patients
    WHERE id = p_id;

    SET total_fee = days * 1000000;
END //

DELIMITER ;