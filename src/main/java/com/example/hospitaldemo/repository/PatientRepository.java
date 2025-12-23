package com.example.hospitaldemo.repository;

import com.example.hospitaldemo.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
