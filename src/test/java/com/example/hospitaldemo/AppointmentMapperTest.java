package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.AAppointmentDto;
import com.example.hospitaldemo.model.Appointment;
import com.example.hospitaldemo.model.Doctor;
import com.example.hospitaldemo.model.Patient;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import static org.junit.jupiter.api.Assertions.*;

class AppointmentMapperTest {

    private final AppointmentMapper mapper = Mappers.getMapper(AppointmentMapper.class);

    @Test
    void toDtoTest() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setDate("2025-12-25");
        appointment.setTime("10:00");
        appointment.setReason("General Checkup");

        AAppointmentDto dto = mapper.toDto(appointment);

        assertNotNull(dto);
        assertEquals(appointment.getId(), dto.getId());
        assertEquals(appointment.getDate(), dto.getDate());
    }

    @Test
    void toEntityTest() {
        AAppointmentDto dto = new AAppointmentDto();
        dto.setId(1L);
        dto.setDate("2025-12-26");
        dto.setNotes("Follow up");

        Appointment entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getDate(), entity.getDate());
    }
}