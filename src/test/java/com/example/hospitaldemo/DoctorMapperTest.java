package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.ADoctorDto;
import com.example.hospitaldemo.model.Doctor;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DoctorMapperTest {

    private final DoctorMapper mapper = Mappers.getMapper(DoctorMapper.class);

    @Test
    void toDtoTest() {
        Doctor doctor = new Doctor();
        doctor.setId(1L);
        doctor.setFirstName("Арман");
        doctor.setLastName("Ибраев");

        ADoctorDto dto = mapper.toDto(doctor);

        assertNotNull(dto);
        assertEquals(doctor.getId(), dto.getId());
        assertEquals(doctor.getFirstName(), dto.getFirstName());
    }

    @Test
    void toEntityTest() {
        ADoctorDto dto = new ADoctorDto();
        dto.setFirstName("Айдос");
        dto.setSpecialization("Хирург");

        Doctor entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getFirstName(), entity.getFirstName());
        assertEquals(dto.getSpecialization(), entity.getSpecialization());
    }
}