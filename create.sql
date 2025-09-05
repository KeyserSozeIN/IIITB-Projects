-- create.sql - Table creation commands for Hospital Management System

-- Patients table for registering new patients
CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    contact VARCHAR(20) UNIQUE, NOT NULL,
    medical_history TEXT
);


-- Rooms table for room/bed assignments
CREATE TABLE rooms (
    room_number VARCHAR(20) PRIMARY KEY,
    patient_id INT UNIQUE
);

-- Appointments table for scheduling
CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_name VARCHAR(100) NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL
);

-- Medical records table for patient diagnoses and treatments
CREATE TABLE medical_records (
    record_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    diagnosis TEXT NOT NULL,
    treatment_details TEXT NOT NULL
);

