package com.example.parcial2;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_cine")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer aforo;
    private String telefono;
    private String horario;

    // Relación inversa con Cine (no dueño de la relación)
    @OneToOne(mappedBy = "detalle")
    private Cine cine;
}
