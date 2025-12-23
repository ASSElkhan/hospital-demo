package com.example.hospitaldemo.repository;

import com.example.hospitaldemo.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
