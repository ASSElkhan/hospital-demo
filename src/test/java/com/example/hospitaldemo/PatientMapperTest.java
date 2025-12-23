package com.example.hospitaldemo.mapper;

import com.example.hospitaldemo.DTO.APatientDto;
import com.example.hospitaldemo.model.Patient;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PatientMapperTest {

    private final PatientMapper mapper = Mappers.getMapper(PatientMapper.class);

    @Test
    void toDtoTest() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFirstName("Айгүл");
        patient.setLastName("Сәдуақасова");
        patient.setAge(25);

        APatientDto dto = mapper.toDto(patient);

        assertNotNull(dto);
        assertEquals(patient.getFirstName(), dto.getFirstName());
        assertEquals(patient.getAge(), dto.getAge());
    }

    @Test
    void toEntityTest() {
        APatientDto dto = APatientDto.builder()
                .firstName("Марат")
                .lastName("Әлиев")
                .age(30)
                .build();

        Patient entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getFirstName(), entity.getFirstName());
        assertEquals(dto.getAge(), entity.getAge());
    }
}