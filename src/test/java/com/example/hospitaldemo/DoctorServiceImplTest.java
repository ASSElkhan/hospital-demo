package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.mapper.DoctorMapper;
import com.example.hospitaldemo.model.Doctor;
import com.example.hospitaldemo.repository.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DoctorServiceImplTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DoctorMapper doctorMapper;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor;
    private ADoctorDto doctorDto;

    @BeforeEach
    void setUp() {
        doctor = new Doctor();
        doctor.setId(1L);
        doctor.setFirstName("Арман");

        doctorDto = new ADoctorDto();
        doctorDto.setId(1L);
        doctorDto.setFirstName("Арман");
    }

    @Test
    void getDoctorByIdTest() {
        // Mock-тың мінез-құлқын анықтаймыз
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));
        when(doctorMapper.toDto(doctor)).thenReturn(doctorDto);

        // Тестіленетін методты шақырамыз
        ADoctorDto result = doctorService.getDoctorById(1L);

        // Тексереміз
        assertNotNull(result);
        assertEquals("Арман", result.getFirstName());
        verify(doctorRepository, times(1)).findById(1L);
    }

    @Test
    void saveDoctorTest() {
        when(doctorMapper.toEntity(doctorDto)).thenReturn(doctor);
        when(doctorRepository.save(doctor)).thenReturn(doctor);

        Doctor savedDoctor = doctorService.saveDoctor(doctorDto);

        assertNotNull(savedDoctor);
        verify(doctorRepository, times(1)).save(doctor);
    }

    @Test
    void deleteDoctorTest() {
        doNothing().when(doctorRepository).deleteById(1L);

        doctorService.deleteDoctor(1L);

        verify(doctorRepository, times(1)).deleteById(1L);
    }
}