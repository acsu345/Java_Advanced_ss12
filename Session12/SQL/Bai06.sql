USE HospitalDB;
CREATE TABLE prescriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    medicine_id INT,
    quantity_sold INT,
    sale_date DATE,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);

INSERT INTO prescriptions(medicine_id, quantity_sold, sale_date) VALUES
(1, 10, '2024-06-01'),
(2, 5, '2024-06-01'),
(1, 3, '2024-06-02');

CREATE TABLE prescriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    medicine_id INT,
    quantity_sold INT,
    sale_date DATE,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id)
);

INSERT INTO prescriptions(medicine_id, quantity_sold, sale_date) VALUES
(1, 10, '2024-06-01'),
(2, 5, '2024-06-01'),
(1, 3, '2024-06-02');
DELIMITER //

CREATE PROCEDURE CalculatePrescriptionTotal(
    IN p_id INT,
    OUT p_total DECIMAL(18,2)
)
BEGIN
    SELECT m.price * p.quantity_sold
    INTO p_total
    FROM prescriptions p
    JOIN medicines m ON p.medicine_id = m.id
    WHERE p.id = p_id;
END //

DELIMITER ;
DELIMITER //

CREATE PROCEDURE GetDailyRevenue(
    IN p_date DATE,
    OUT p_revenue DECIMAL(18,2)
)
BEGIN
    SELECT SUM(m.price * p.quantity_sold)
    INTO p_revenue
    FROM prescriptions p
    JOIN medicines m ON p.medicine_id = m.id
    WHERE p.sale_date = p_date;
END //

DELIMITER ;