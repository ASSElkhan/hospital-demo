package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.model.Doctor;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    ADoctorDto toDto(Doctor doctor);
    Doctor toEntity(ADoctorDto dto);
     List<ADoctorDto> toDtos(List<Doctor> doctors);
}
