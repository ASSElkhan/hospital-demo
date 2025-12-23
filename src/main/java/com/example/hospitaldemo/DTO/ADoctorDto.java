package com.example.hospitaldemo.DTO;

import lombok.Data;

@Data
public class ADoctorDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialization;
    private String email;
    private String phone;
}
