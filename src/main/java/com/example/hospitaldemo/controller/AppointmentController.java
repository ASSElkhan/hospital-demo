package com.example.hospitaldemo.controller;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.model.Appointment;
import com.example.hospitaldemo.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    public List<AAppointmentDto> getAll() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    public AAppointmentDto getById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @PostMapping
    public Appointment create(@RequestBody AAppointmentDto appointmentDto) {
        return appointmentService.saveAppointment(appointmentDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
    }
}
