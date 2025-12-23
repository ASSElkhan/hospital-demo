package com.example.hospitaldemo.repository;

import com.example.hospitaldemo.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
