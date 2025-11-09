CREATE DATABASE mini_uber;
USE mini_uber;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    type ENUM('RIDER','DRIVER') NOT NULL,
    location VARCHAR(100),
    payment_method VARCHAR(50),
    car_model VARCHAR(50),
    is_available BOOLEAN DEFAULT TRUE
);

CREATE TABLE rides (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rider_id INT NOT NULL,
    driver_id INT,
    pickup VARCHAR(100),
    destination VARCHAR(100),
    distance DOUBLE,
    fare DOUBLE,
    status VARCHAR(50),
    FOREIGN KEY (rider_id) REFERENCES users(id),
    FOREIGN KEY (driver_id) REFERENCES users(id)
);
