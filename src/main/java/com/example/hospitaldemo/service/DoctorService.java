package com.example.hospitaldemo.service;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.model.Doctor;
import java.util.List;

public interface DoctorService {
    List<ADoctorDto> getAllDoctors();
    ADoctorDto getDoctorById(Long id);
    Doctor saveDoctor(ADoctorDto doctorDto);
    void deleteDoctor(Long id);
}
