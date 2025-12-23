package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.model.Patient;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface PatientMapper {

    public APatientDto toDto(Patient patient);

    public Patient toEntity(APatientDto dto);

    public List<APatientDto> toDtos(List<Patient> Patients);

}


