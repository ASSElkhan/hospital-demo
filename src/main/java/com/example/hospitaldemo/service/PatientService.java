package com.example.hospitaldemo.service;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.model.Patient;
import java.util.List;

public interface PatientService {
    List<APatientDto> getAllPatients();
    APatientDto getPatientById(Long id);
    Patient savePatient(APatientDto patientDto);
    void deletePatient(Long id);
}
