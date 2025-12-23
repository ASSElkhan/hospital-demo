package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.model.Appointment;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    AAppointmentDto toDto(Appointment appointment);
    Appointment toEntity(AAppointmentDto dto);
    List<AAppointmentDto> toDtos(List<Appointment> appointments);
}
