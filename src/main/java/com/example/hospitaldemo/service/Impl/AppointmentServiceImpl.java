package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.mapper.AppointmentMapper;
import com.example.hospitaldemo.model.Appointment;
import com.example.hospitaldemo.repository.AppointmentRepository;
import com.example.hospitaldemo.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public List<AAppointmentDto> getAllAppointments() {
        List<AAppointmentDto> appointmentDtos = appointmentMapper.toDtos(appointmentRepository.findAll());
        return appointmentDtos;
    }

    @Override
    public AAppointmentDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        return appointmentMapper.toDto(appointment);
    }

    @Override
    public Appointment saveAppointment(AAppointmentDto appointmentDto) {

        Appointment appointment = appointmentMapper.toEntity(appointmentDto);
        return appointmentRepository.save(appointment);
    }

    @Override
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
