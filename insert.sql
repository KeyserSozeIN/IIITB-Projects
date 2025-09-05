-- Insert sample data for all tables
-- Insert dummy doctors

-- Insert dummy patients
INSERT INTO patients (name, contact, medical_history) VALUES
('John Smith', '555-111-2222', 'Hypertension, Diabetes Type 2'),
('Mary Johnson', '555-222-3333', 'Asthma'),
('James Wilson', '555-333-4444', 'Previous heart surgery in 2020'),
('Patricia Brown', '555-444-5555', 'Allergic to penicillin'),
('Robert Davis', '555-555-6666', 'No significant medical history');

-- Insert dummy room assignments
INSERT INTO rooms (room_number, patient_id) VALUES
('A101', 1),
('B205', 3),
('C310', 4);

-- Insert dummy appointments
INSERT INTO appointments (patient_id, doctor_name, appointment_date, appointment_time) VALUES
(1, 'Dr. Sarah Johnson', '2025-05-15', '09:30:00'),
(2, 'Dr. Emily Chen', '2025-05-15', '10:45:00'),
(3, 'Dr. Michael Lee', '2025-05-16', '14:15:00'),
(4, 'Dr. Robert Garcia', '2025-05-17', '11:00:00'),
(5, 'Dr. Lisa Patel', '2025-05-18', '16:30:00');

-- Insert dummy medical records
INSERT INTO medical_records (patient_id, diagnosis, treatment_details) VALUES
(1, 'Unstable angina', 'Prescribed nitroglycerin and scheduled for angiogram'),
(2, 'Acute bronchitis', 'Prescribed antibiotics and inhaler'),
(3, 'Migraine', 'Prescribed sumatriptan and recommended rest'),
(4, 'Fractured wrist', 'Applied cast, prescribed pain medication'),
(5, 'Viral infection', 'Recommended rest and increased fluid intake');

