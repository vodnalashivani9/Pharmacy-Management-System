CREATE DATABASE IF NOT EXISTS pharmacy;
USE pharmacy;

CREATE TABLE IF NOT EXISTS medicines (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    quantity INT,
    price DOUBLE
);

INSERT INTO medicines (id, name, quantity, price)
VALUES (1, 'Dolo', 5, 20);