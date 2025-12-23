CREATE TABLE t_doctor (
                          id BIGSERIAL PRIMARY KEY,
                          first_name VARCHAR(255),
                          last_name VARCHAR(255),
                          specialization VARCHAR(255),
                          email VARCHAR(255),
                          phone VARCHAR(255)
);

CREATE TABLE t_patient (
                           id BIGSERIAL PRIMARY KEY,
                           first_name VARCHAR(255),
                           last_name VARCHAR(255),
                           age INT,
                           email VARCHAR(255),
                           phone_number VARCHAR(255)
);

CREATE TABLE t_appointment (
                               id BIGSERIAL PRIMARY KEY,
                               doctor_id BIGINT REFERENCES t_doctor(id),
                               patient_id BIGINT REFERENCES t_patient(id),
                               date VARCHAR(50),
                               time VARCHAR(50),
                               appointment_reason TEXT
);