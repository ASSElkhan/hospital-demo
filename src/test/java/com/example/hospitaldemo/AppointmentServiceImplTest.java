package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.mapper.AppointmentMapper;
import com.example.hospitaldemo.model.Appointment;
import com.example.hospitaldemo.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceImplTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private AppointmentMapper appointmentMapper;

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    private Appointment appointment;
    private AAppointmentDto appointmentDto;

    @BeforeEach
    void setUp() {
        appointment = new Appointment();
        appointment.setId(1L);
        appointment.setDate("2025-10-10");

        appointmentDto = new AAppointmentDto();
        appointmentDto.setId(1L);
        appointmentDto.setDate("2025-10-10");
    }

    @Test
    void getAllAppointmentsTest() {
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(appointment);

        when(appointmentRepository.findAll()).thenReturn(appointments);
        when(appointmentMapper.toDtos(appointments)).thenReturn(List.of(appointmentDto));

        List<AAppointmentDto> result = appointmentService.getAllAppointments();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(appointmentRepository, times(1)).findAll();
    }

    @Test
    void getAppointmentByIdTest() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));
        when(appointmentMapper.toDto(appointment)).thenReturn(appointmentDto);

        AAppointmentDto result = appointmentService.getAppointmentById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(appointmentRepository, times(1)).findById(1L);
    }

    @Test
    void saveAppointmentTest() {
        when(appointmentMapper.toEntity(appointmentDto)).thenReturn(appointment);
        when(appointmentRepository.save(appointment)).thenReturn(appointment);

        Appointment result = appointmentService.saveAppointment(appointmentDto);

        assertNotNull(result);
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void deleteAppointmentTest() {
        Long id = 1L;
        doNothing().when(appointmentRepository).deleteById(id);

        appointmentService.deleteAppointment(id);

        verify(appointmentRepository, times(1)).deleteById(id);
    }
}