package com.example.hospitaldemo.controller;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.model.Doctor;
import com.example.hospitaldemo.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public List<ADoctorDto> getAll() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public ADoctorDto getById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @PostMapping
    public Doctor create(@RequestBody ADoctorDto doctorDto) {
        return doctorService.saveDoctor(doctorDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
    }
}
