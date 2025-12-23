package com.example.hospitaldemo.service;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.model.Appointment;
import java.util.List;

public interface AppointmentService {
    List<AAppointmentDto> getAllAppointments();
    AAppointmentDto getAppointmentById(Long id);
    Appointment saveAppointment(AAppointmentDto appointmentDto);
    void deleteAppointment(Long id);
}
