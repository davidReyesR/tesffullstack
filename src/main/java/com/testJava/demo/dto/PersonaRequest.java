package com.testJava.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PersonaRequest {
    private String nombre;
    private String apellido;
    private LocalDateTime fechaNacimiento;
    private String puesto;
    private long  sueldo;
}
