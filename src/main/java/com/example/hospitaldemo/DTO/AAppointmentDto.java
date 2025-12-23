package com.example.hospitaldemo.DTO;

import lombok.Data;

@Data
public class AAppointmentDto {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private String date;
    private String time;
    private String notes;
}
