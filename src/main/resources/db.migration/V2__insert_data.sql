INSERT INTO t_doctor (first_name, last_name, specialization, email, phone)
VALUES ('Арман', 'Ибраев', 'Кардиолог', 'arman@med.kz', '87012223344');

INSERT INTO t_patient (first_name, last_name, age, email, phone_number)
VALUES ('Айгүл', 'Сәдуақасова', 25, 'aigul@mail.kz', '87775556677');

INSERT INTO t_appointment (doctor_id, patient_id, date, time, appointment_reason)
VALUES (1, 1, '2025-12-25', '10:00', 'Жалпы тексеріс');