package com.example.hospitaldemo.service.Impl;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.mapper.DoctorMapper;
import com.example.hospitaldemo.model.Doctor;
import com.example.hospitaldemo.repository.DoctorRepository;
import com.example.hospitaldemo.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public List<ADoctorDto> getAllDoctors() {
        List<ADoctorDto> doctorDtos = doctorMapper.toDtos(doctorRepository.findAll());
        return doctorDtos;
    }

    @Override
    public ADoctorDto getDoctorById(Long id) {
        ADoctorDto doctorDtos = doctorMapper.toDto(doctorRepository.findById(id).orElse(null));
        return doctorDtos;
    }

    @Override
    public Doctor saveDoctor(ADoctorDto doctorDto) {
        Doctor doctor = doctorMapper.toEntity(doctorDto);
        return doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}
