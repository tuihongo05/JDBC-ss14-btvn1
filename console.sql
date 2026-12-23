CREATE DATABASE IF NOT EXISTS ss14_btvn1;
USE ss14_btvn1;

CREATE TABLE students(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT
);

DELIMITER //
CREATE PROCEDURE add_students(
    IN in_name VARCHAR(100),
    IN in_age INT
)
BEGIN
    INSERT INTO students(name, age)
    VALUES (in_name, in_age);
END //
DELIMITER ;


