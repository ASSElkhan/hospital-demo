package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.mapper.PatientMapper;
import com.example.hospitaldemo.model.Patient;
import com.example.hospitaldemo.repository.PatientRepository;
import com.example.hospitaldemo.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public List<APatientDto> getAllPatients() {
        List<Patient> patients= patientRepository.findAll();
        return patientMapper.toDtos(patients);
    }

    @Override
    public APatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElse(null);
        return patientMapper.toDto(patient);
    }

    @Override
    public Patient savePatient(APatientDto patientDto) {
        Patient patient = patientMapper.toEntity(patientDto);
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}
