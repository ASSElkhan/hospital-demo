package com.example.hospitaldemo.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class APatientDto {
    private Long id;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String phone;
}



