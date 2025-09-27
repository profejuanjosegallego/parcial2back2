package com.example.parcial2.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCineDTO {
    private Long id;
    private Integer aforo;
    private String telefono;
    private String horario;
}
