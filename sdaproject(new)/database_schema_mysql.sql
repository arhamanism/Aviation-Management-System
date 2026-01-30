-- Airport Management System Database Schema (MySQL)
-- Convert from SQL Server to MySQL

-- Create Database
CREATE DATABASE IF NOT EXISTS airpot_management;
USE airpot_management;

-- Aircraft Table
CREATE TABLE IF NOT EXISTS aircraft (
    aircraft_id INT AUTO_INCREMENT PRIMARY KEY,
    registration_number VARCHAR(20) UNIQUE NOT NULL,
    model VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'MAINTENANCE', 'RETIRED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Terminals Table
CREATE TABLE IF NOT EXISTS terminals (
    terminal_id INT AUTO_INCREMENT PRIMARY KEY,
    terminal_name VARCHAR(50) UNIQUE NOT NULL,
    capacity INT NOT NULL,
    status VARCHAR(20) DEFAULT 'OPERATIONAL' CHECK (status IN ('OPERATIONAL', 'MAINTENANCE', 'CLOSED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Gates Table
CREATE TABLE IF NOT EXISTS gates (
    gate_id INT AUTO_INCREMENT PRIMARY KEY,
    gate_number VARCHAR(10) NOT NULL,
    terminal_id INT NOT NULL,
    status VARCHAR(20) DEFAULT 'AVAILABLE' CHECK (status IN ('AVAILABLE', 'OCCUPIED', 'MAINTENANCE')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (terminal_id) REFERENCES terminals(terminal_id) ON DELETE CASCADE,
    UNIQUE KEY unique_gate_terminal (gate_number, terminal_id)
);

-- Flights Table
CREATE TABLE IF NOT EXISTS flights (
    flight_id INT AUTO_INCREMENT PRIMARY KEY,
    flight_number VARCHAR(10) UNIQUE NOT NULL,
    aircraft_id INT NOT NULL,
    origin VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    scheduled_departure DATETIME NOT NULL,
    scheduled_arrival DATETIME NOT NULL,
    gate_id INT,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'DELAYED', 'BOARDING', 'IN_FLIGHT', 'LANDED', 'CANCELLED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (aircraft_id) REFERENCES aircraft(aircraft_id) ON DELETE RESTRICT,
    FOREIGN KEY (gate_id) REFERENCES gates(gate_id) ON DELETE SET NULL
);

-- Passengers Table
CREATE TABLE IF NOT EXISTS passengers (
    passenger_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    passport_number VARCHAR(20) UNIQUE,
    date_of_birth DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_id INT NOT NULL,
    flight_id INT NOT NULL,
    seat_number VARCHAR(10),
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    booking_status VARCHAR(20) DEFAULT 'CONFIRMED' CHECK (booking_status IN ('CONFIRMED', 'CANCELLED', 'COMPLETED')),
    ticket_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE CASCADE,
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE,
    UNIQUE KEY unique_seat_flight (flight_id, seat_number)
);

-- Check-in Table
CREATE TABLE IF NOT EXISTS checkin (
    checkin_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT UNIQUE NOT NULL,
    checkin_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    seat_assigned VARCHAR(10),
    boarding_pass_number VARCHAR(20) UNIQUE NOT NULL,
    checkin_status VARCHAR(20) DEFAULT 'CHECKED_IN' CHECK (checkin_status IN ('CHECKED_IN', 'BOARDED', 'NO_SHOW')),
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);

-- Baggage Table
CREATE TABLE IF NOT EXISTS baggage (
    baggage_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL,
    baggage_tag VARCHAR(20) UNIQUE NOT NULL,
    weight_kg DECIMAL(5, 2) NOT NULL,
    status VARCHAR(20) DEFAULT 'CHECKED_IN' CHECK (status IN ('CHECKED_IN', 'LOADED', 'IN_TRANSIT', 'DELIVERED', 'LOST')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);

-- Staff Table
CREATE TABLE IF NOT EXISTS staff (
    staff_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(20) NOT NULL CHECK (role IN ('PILOT', 'CABIN_CREW', 'GROUND_STAFF', 'ADMIN')),
    employee_id VARCHAR(20) UNIQUE NOT NULL,
    hire_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'ON_LEAVE', 'TERMINATED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Runway Schedule Table
CREATE TABLE IF NOT EXISTS runway_schedule (
    schedule_id INT AUTO_INCREMENT PRIMARY KEY,
    flight_id INT NOT NULL,
    runway_number VARCHAR(10) NOT NULL,
    scheduled_time DATETIME NOT NULL,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'IN_USE', 'COMPLETED', 'CANCELLED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE,
    UNIQUE KEY unique_runway_time (runway_number, scheduled_time)
);

-- Flight Status Table
CREATE TABLE IF NOT EXISTS flight_status (
    status_id INT AUTO_INCREMENT PRIMARY KEY,
    flight_id INT NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('ON_TIME', 'DELAYED', 'BOARDING', 'IN_FLIGHT', 'LANDED', 'CANCELLED')),
    actual_departure DATETIME,
    actual_arrival DATETIME,
    delay_reason TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE
);

-- Payments Table
CREATE TABLE IF NOT EXISTS payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(20) NOT NULL CHECK (payment_method IN ('CREDIT_CARD', 'DEBIT_CARD', 'CASH', 'ONLINE')),
    payment_status VARCHAR(20) DEFAULT 'PENDING' CHECK (payment_status IN ('PENDING', 'COMPLETED', 'REFUNDED', 'FAILED')),
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    transaction_id VARCHAR(50) UNIQUE,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);

-- Security Logs Table
CREATE TABLE IF NOT EXISTS security_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_id INT,
    staff_id INT,
    clearance_type VARCHAR(20) NOT NULL CHECK (clearance_type IN ('PASSENGER', 'STAFF', 'VISITOR')),
    clearance_status VARCHAR(20) DEFAULT 'PENDING' CHECK (clearance_status IN ('APPROVED', 'DENIED', 'PENDING')),
    security_check_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes TEXT,
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE SET NULL,
    FOREIGN KEY (staff_id) REFERENCES staff(staff_id) ON DELETE SET NULL
);

-- Maintenance Table
CREATE TABLE IF NOT EXISTS maintenance (
    maintenance_id INT AUTO_INCREMENT PRIMARY KEY,
    aircraft_id INT NOT NULL,
    maintenance_type VARCHAR(20) NOT NULL CHECK (maintenance_type IN ('ROUTINE', 'REPAIR', 'INSPECTION', 'OVERHAUL')),
    scheduled_date DATETIME NOT NULL,
    completion_date DATETIME,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED')),
    description TEXT,
    cost DECIMAL(10, 2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (aircraft_id) REFERENCES aircraft(aircraft_id) ON DELETE CASCADE
);

-- Feedback Table
CREATE TABLE IF NOT EXISTS feedback (
    feedback_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_id INT,
    booking_id INT,
    rating INT CHECK (rating >= 1 AND rating <= 5),
    feedback_type VARCHAR(20) NOT NULL CHECK (feedback_type IN ('COMPLIMENT', 'COMPLAINT', 'SUGGESTION')),
    comments TEXT,
    status VARCHAR(20) DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'REVIEWED', 'RESOLVED')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE RESTRICT,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE RESTRICT
);

-- Indexes for performance
CREATE INDEX idx_flight_departure ON flights(scheduled_departure);
CREATE INDEX idx_flight_status ON flights(status);
CREATE INDEX idx_booking_passenger ON bookings(passenger_id);
CREATE INDEX idx_booking_flight ON bookings(flight_id);
CREATE INDEX idx_baggage_status ON baggage(status);
CREATE INDEX idx_staff_role ON staff(role);
CREATE INDEX idx_payment_status ON payments(payment_status);
CREATE INDEX idx_maintenance_status ON maintenance(status);

-- Insert sample data for testing
INSERT INTO aircraft (registration_number, model, capacity, status) VALUES
('N1001', 'Boeing 747', 416, 'ACTIVE'),
('N2002', 'Airbus A380', 555, 'ACTIVE'),
('N3003', 'Boeing 787', 242, 'ACTIVE');

INSERT INTO terminals (terminal_name, capacity, status) VALUES
('Terminal A', 5000, 'OPERATIONAL'),
('Terminal B', 4500, 'OPERATIONAL'),
('Terminal C', 3500, 'OPERATIONAL');

INSERT INTO gates (gate_number, terminal_id, status) VALUES
('A1', 1, 'AVAILABLE'),
('A2', 1, 'AVAILABLE'),
('B1', 2, 'AVAILABLE'),
('B2', 2, 'AVAILABLE'),
('C1', 3, 'AVAILABLE');

INSERT INTO passengers (first_name, last_name, email, phone, passport_number, date_of_birth) VALUES
('John', 'Doe', 'john.doe@example.com', '123-456-7890', 'AB123456', '1990-01-15'),
('Jane', 'Smith', 'jane.smith@example.com', '098-765-4321', 'CD789012', '1992-05-20'),
('Michael', 'Johnson', 'michael.j@example.com', '555-1234', 'EF345678', '1985-03-10');

INSERT INTO staff (first_name, last_name, email, phone, role, employee_id, hire_date, status) VALUES
('Captain', 'Wilson', 'captain.wilson@airline.com', '555-0001', 'PILOT', 'EMP001', '2015-06-01', 'ACTIVE'),
('Alice', 'Brown', 'alice.brown@airline.com', '555-0002', 'CABIN_CREW', 'EMP002', '2018-08-15', 'ACTIVE'),
('Bob', 'Davis', 'bob.davis@airline.com', '555-0003', 'GROUND_STAFF', 'EMP003', '2020-01-10', 'ACTIVE');

PRINT 'Database schema and sample data created successfully!';
