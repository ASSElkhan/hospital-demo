package com.example.hospitaldemo.controller;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.model.Patient;
import com.example.hospitaldemo.service.PatientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<APatientDto> getAll() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public APatientDto getById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @PostMapping
    public Patient create(@RequestBody APatientDto patientDto) {
        return patientService.savePatient(patientDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        patientService.deletePatient(id);
    }
}
