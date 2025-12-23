package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.mapper.PatientMapper;
import com.example.hospitaldemo.model.Patient;
import com.example.hospitaldemo.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceImplTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientServiceImpl patientService;

    private Patient patient;
    private APatientDto patientDto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setFirstName("Айгүл");

        patientDto = new APatientDto();
        patientDto.setId(1L);
        patientDto.setFirstName("Айгүл");
    }

    @Test
    void getPatientByIdTest() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientMapper.toDto(patient)).thenReturn(patientDto);

        APatientDto result = patientService.getPatientById(1L);

        assertNotNull(result);
        assertEquals("Айгүл", result.getFirstName());
        verify(patientRepository, times(1)).findById(1L);
    }

    @Test
    void getAllPatientsTest() {
        List<Patient> patients = new ArrayList<>();
        patients.add(patient);

        when(patientRepository.findAll()).thenReturn(patients);
        when(patientMapper.toDtos(patients)).thenReturn(List.of(patientDto));

        List<APatientDto> result = patientService.getAllPatients();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        verify(patientRepository, times(1)).findAll();
    }

    @Test
    void savePatientTest() {
        when(patientMapper.toEntity(patientDto)).thenReturn(patient);
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientService.savePatient(patientDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void deletePatientTest() {
        Long patientId = 1L;
        doNothing().when(patientRepository).deleteById(patientId);

        patientService.deletePatient(patientId);

        verify(patientRepository, times(1)).deleteById(patientId);
    }
}