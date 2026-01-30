-- Airline & Airport Management System Database Schema
-- SQL Server (T-SQL) for SSMS
-- FIXED VERSION - Resolves cascade path issues

-- Drop database if exists (use with caution - deletes all data!)
-- Uncomment the next 3 lines if you want to start fresh:
-- IF EXISTS (SELECT * FROM sys.databases WHERE name = 'airport_management')
-- BEGIN
--     DROP DATABASE airport_management;
-- END
-- GO

-- Create Database
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'airport_management')
BEGIN
    CREATE DATABASE airport_management;
END
GO

USE airport_management;
GO

-- Drop existing tables if they exist (in reverse dependency order)
IF OBJECT_ID('feedback', 'U') IS NOT NULL DROP TABLE feedback;
IF OBJECT_ID('maintenance', 'U') IS NOT NULL DROP TABLE maintenance;
IF OBJECT_ID('security_logs', 'U') IS NOT NULL DROP TABLE security_logs;
IF OBJECT_ID('payments', 'U') IS NOT NULL DROP TABLE payments;
IF OBJECT_ID('flight_status', 'U') IS NOT NULL DROP TABLE flight_status;
IF OBJECT_ID('runway_schedule', 'U') IS NOT NULL DROP TABLE runway_schedule;
IF OBJECT_ID('baggage', 'U') IS NOT NULL DROP TABLE baggage;
IF OBJECT_ID('checkin', 'U') IS NOT NULL DROP TABLE checkin;
IF OBJECT_ID('bookings', 'U') IS NOT NULL DROP TABLE bookings;
IF OBJECT_ID('flights', 'U') IS NOT NULL DROP TABLE flights;
IF OBJECT_ID('gates', 'U') IS NOT NULL DROP TABLE gates;
IF OBJECT_ID('terminals', 'U') IS NOT NULL DROP TABLE terminals;
IF OBJECT_ID('aircraft', 'U') IS NOT NULL DROP TABLE aircraft;
IF OBJECT_ID('passengers', 'U') IS NOT NULL DROP TABLE passengers;
IF OBJECT_ID('staff', 'U') IS NOT NULL DROP TABLE staff;
GO

-- Aircraft Table
CREATE TABLE aircraft (
    aircraft_id INT PRIMARY KEY IDENTITY(1,1),
    registration_number VARCHAR(20) UNIQUE NOT NULL,
    model VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'MAINTENANCE', 'RETIRED')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
GO

-- Terminals Table
CREATE TABLE terminals (
    terminal_id INT PRIMARY KEY IDENTITY(1,1),
    terminal_name VARCHAR(50) UNIQUE NOT NULL,
    capacity INT NOT NULL,
    status VARCHAR(20) DEFAULT 'OPERATIONAL' CHECK (status IN ('OPERATIONAL', 'MAINTENANCE', 'CLOSED')),
    created_at DATETIME DEFAULT GETDATE()
);
GO

-- Gates Table
CREATE TABLE gates (
    gate_id INT PRIMARY KEY IDENTITY(1,1),
    gate_number VARCHAR(10) NOT NULL,
    terminal_id INT NOT NULL,
    status VARCHAR(20) DEFAULT 'AVAILABLE' CHECK (status IN ('AVAILABLE', 'OCCUPIED', 'MAINTENANCE')),
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (terminal_id) REFERENCES terminals(terminal_id) ON DELETE CASCADE,
    CONSTRAINT unique_gate_terminal UNIQUE (gate_number, terminal_id)
);
GO

-- Flights Table
CREATE TABLE flights (
    flight_id INT PRIMARY KEY IDENTITY(1,1),
    flight_number VARCHAR(10) UNIQUE NOT NULL,
    aircraft_id INT NOT NULL,
    origin VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    scheduled_departure DATETIME NOT NULL,
    scheduled_arrival DATETIME NOT NULL,
    gate_id INT,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'DELAYED', 'BOARDING', 'IN_FLIGHT', 'LANDED', 'CANCELLED')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (aircraft_id) REFERENCES aircraft(aircraft_id) ON DELETE NO ACTION,
    FOREIGN KEY (gate_id) REFERENCES gates(gate_id) ON DELETE SET NULL
);
GO

-- Passengers Table
CREATE TABLE passengers (
    passenger_id INT PRIMARY KEY IDENTITY(1,1),
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    passport_number VARCHAR(20) UNIQUE,
    date_of_birth DATE,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
GO

-- Bookings Table
CREATE TABLE bookings (
    booking_id INT PRIMARY KEY IDENTITY(1,1),
    passenger_id INT NOT NULL,
    flight_id INT NOT NULL,
    seat_number VARCHAR(10),
    booking_date DATETIME DEFAULT GETDATE(),
    booking_status VARCHAR(20) DEFAULT 'CONFIRMED' CHECK (booking_status IN ('CONFIRMED', 'CANCELLED', 'COMPLETED')),
    ticket_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE CASCADE,
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE,
    CONSTRAINT unique_seat_flight UNIQUE (flight_id, seat_number)
);
GO

-- Check-in Table
CREATE TABLE checkin (
    checkin_id INT PRIMARY KEY IDENTITY(1,1),
    booking_id INT UNIQUE NOT NULL,
    checkin_time DATETIME DEFAULT GETDATE(),
    seat_assigned VARCHAR(10),
    boarding_pass_number VARCHAR(20) UNIQUE NOT NULL,
    checkin_status VARCHAR(20) DEFAULT 'CHECKED_IN' CHECK (checkin_status IN ('CHECKED_IN', 'BOARDED', 'NO_SHOW')),
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);
GO

-- Baggage Table
CREATE TABLE baggage (
    baggage_id INT PRIMARY KEY IDENTITY(1,1),
    booking_id INT NOT NULL,
    baggage_tag VARCHAR(20) UNIQUE NOT NULL,
    weight_kg DECIMAL(5, 2) NOT NULL,
    status VARCHAR(20) DEFAULT 'CHECKED_IN' CHECK (status IN ('CHECKED_IN', 'LOADED', 'IN_TRANSIT', 'DELIVERED', 'LOST')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);
GO

-- Staff Table
CREATE TABLE staff (
    staff_id INT PRIMARY KEY IDENTITY(1,1),
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(20) NOT NULL CHECK (role IN ('PILOT', 'CABIN_CREW', 'GROUND_STAFF', 'ADMIN')),
    employee_id VARCHAR(20) UNIQUE NOT NULL,
    hire_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'ON_LEAVE', 'TERMINATED')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
GO

-- Runway Schedule Table
CREATE TABLE runway_schedule (
    schedule_id INT PRIMARY KEY IDENTITY(1,1),
    flight_id INT NOT NULL,
    runway_number VARCHAR(10) NOT NULL,
    scheduled_time DATETIME NOT NULL,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'IN_USE', 'COMPLETED', 'CANCELLED')),
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE,
    CONSTRAINT unique_runway_time UNIQUE (runway_number, scheduled_time)
);
GO

-- Flight Status Table
CREATE TABLE flight_status (
    status_id INT PRIMARY KEY IDENTITY(1,1),
    flight_id INT NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('ON_TIME', 'DELAYED', 'BOARDING', 'IN_FLIGHT', 'LANDED', 'CANCELLED')),
    actual_departure DATETIME,
    actual_arrival DATETIME,
    delay_reason NVARCHAR(MAX),
    updated_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id) ON DELETE CASCADE
);
GO

-- Payments Table
CREATE TABLE payments (
    payment_id INT PRIMARY KEY IDENTITY(1,1),
    booking_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(20) NOT NULL CHECK (payment_method IN ('CREDIT_CARD', 'DEBIT_CARD', 'CASH', 'ONLINE')),
    payment_status VARCHAR(20) DEFAULT 'PENDING' CHECK (payment_status IN ('PENDING', 'COMPLETED', 'REFUNDED', 'FAILED')),
    payment_date DATETIME DEFAULT GETDATE(),
    transaction_id VARCHAR(50) UNIQUE,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);
GO

-- Security Logs Table
CREATE TABLE security_logs (
    log_id INT PRIMARY KEY IDENTITY(1,1),
    passenger_id INT,
    staff_id INT,
    clearance_type VARCHAR(20) NOT NULL CHECK (clearance_type IN ('PASSENGER', 'STAFF', 'VISITOR')),
    clearance_status VARCHAR(20) DEFAULT 'PENDING' CHECK (clearance_status IN ('APPROVED', 'DENIED', 'PENDING')),
    security_check_time DATETIME DEFAULT GETDATE(),
    notes NVARCHAR(MAX),
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE SET NULL,
    FOREIGN KEY (staff_id) REFERENCES staff(staff_id) ON DELETE SET NULL
);
GO

-- Maintenance Table
CREATE TABLE maintenance (
    maintenance_id INT PRIMARY KEY IDENTITY(1,1),
    aircraft_id INT NOT NULL,
    maintenance_type VARCHAR(20) NOT NULL CHECK (maintenance_type IN ('ROUTINE', 'REPAIR', 'INSPECTION', 'OVERHAUL')),
    scheduled_date DATETIME NOT NULL,
    completion_date DATETIME,
    status VARCHAR(20) DEFAULT 'SCHEDULED' CHECK (status IN ('SCHEDULED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED')),
    description NVARCHAR(MAX),
    cost DECIMAL(10, 2),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (aircraft_id) REFERENCES aircraft(aircraft_id) ON DELETE CASCADE
);
GO

-- Feedback Table (FIXED - Changed to NO ACTION to avoid cascade path conflicts)
CREATE TABLE feedback (
    feedback_id INT PRIMARY KEY IDENTITY(1,1),
    passenger_id INT,
    booking_id INT,
    rating INT CHECK (rating >= 1 AND rating <= 5),
    feedback_type VARCHAR(20) NOT NULL CHECK (feedback_type IN ('COMPLIMENT', 'COMPLAINT', 'SUGGESTION')),
    comments NVARCHAR(MAX),
    status VARCHAR(20) DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'REVIEWED', 'RESOLVED')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id) ON DELETE NO ACTION,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE NO ACTION
);
GO

-- Indexes for performance
CREATE INDEX idx_flight_departure ON flights(scheduled_departure);
CREATE INDEX idx_flight_status ON flights(status);
CREATE INDEX idx_booking_passenger ON bookings(passenger_id);
CREATE INDEX idx_booking_flight ON bookings(flight_id);
CREATE INDEX idx_baggage_status ON baggage(status);
CREATE INDEX idx_staff_role ON staff(role);
CREATE INDEX idx_payment_status ON payments(payment_status);
CREATE INDEX idx_maintenance_status ON maintenance(status);
GO

-- Triggers to update updated_at timestamp
CREATE TRIGGER trg_aircraft_updated ON aircraft
AFTER UPDATE
AS
BEGIN
    UPDATE aircraft SET updated_at = GETDATE()
    FROM aircraft a
    INNER JOIN inserted i ON a.aircraft_id = i.aircraft_id;
END;
GO

CREATE TRIGGER trg_flights_updated ON flights
AFTER UPDATE
AS
BEGIN
    UPDATE flights SET updated_at = GETDATE()
    FROM flights f
    INNER JOIN inserted i ON f.flight_id = i.flight_id;
END;
GO

CREATE TRIGGER trg_passengers_updated ON passengers
AFTER UPDATE
AS
BEGIN
    UPDATE passengers SET updated_at = GETDATE()
    FROM passengers p
    INNER JOIN inserted i ON p.passenger_id = i.passenger_id;
END;
GO

CREATE TRIGGER trg_baggage_updated ON baggage
AFTER UPDATE
AS
BEGIN
    UPDATE baggage SET updated_at = GETDATE()
    FROM baggage b
    INNER JOIN inserted i ON b.baggage_id = i.baggage_id;
END;
GO

CREATE TRIGGER trg_staff_updated ON staff
AFTER UPDATE
AS
BEGIN
    UPDATE staff SET updated_at = GETDATE()
    FROM staff s
    INNER JOIN inserted i ON s.staff_id = i.staff_id;
END;
GO

CREATE TRIGGER trg_flight_status_updated ON flight_status
AFTER UPDATE
AS
BEGIN
    UPDATE flight_status SET updated_at = GETDATE()
    FROM flight_status fs
    INNER JOIN inserted i ON fs.status_id = i.status_id;
END;
GO

CREATE TRIGGER trg_maintenance_updated ON maintenance
AFTER UPDATE
AS
BEGIN
    UPDATE maintenance SET updated_at = GETDATE()
    FROM maintenance m
    INNER JOIN inserted i ON m.maintenance_id = i.maintenance_id;
END;
GO

CREATE TRIGGER trg_feedback_updated ON feedback
AFTER UPDATE
AS
BEGIN
    UPDATE feedback SET updated_at = GETDATE()
    FROM feedback f
    INNER JOIN inserted i ON f.feedback_id = i.feedback_id;
END;
GO

PRINT 'Database schema created successfully!';
GO

