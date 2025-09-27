package com.example.parcial2;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "cines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String direccion;

    // Relación 1:1 con DetalleCine
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detalle_id")
    private DetalleCine detalle;

    // Relación 1:N con Sala
    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Sala> salas = new ArrayList<>();
}
