-- alter.sql - Foreign key constraints for Hospital Management System

-- Add foreign key to rooms table
ALTER TABLE rooms 
ADD CONSTRAINT fk_rooms_patient 
FOREIGN KEY (patient_id) REFERENCES patients(patient_id);

-- Add foreign keys to appointments table
ALTER TABLE appointments 
ADD CONSTRAINT fk_appointments_patient 
FOREIGN KEY (patient_id) REFERENCES patients(patient_id);

-- Add foreign keys to medical_records table
ALTER TABLE medical_records 
ADD CONSTRAINT fk_medical_records_patient 
FOREIGN KEY (patient_id) REFERENCES patients(patient_id);



