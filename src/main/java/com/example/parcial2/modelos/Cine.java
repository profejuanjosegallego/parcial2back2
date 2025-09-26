package com.example.parcial2.modelos;

import jakarta.persistence.*; // Paquete de JPA
import lombok.Data; // Para getters, setters, constructores
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Entity
@Table(name = "cines")
@Data // Genera Getters, Setters, toString, hashCode y equals
@NoArgsConstructor // Genera constructor sin argumentos
@AllArgsConstructor // Genera constructor con todos los argumentos
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String nit;

    // Relación OneToOne (Propietaria o Inversa). mappedBy indica que DetalleCine tiene la JoinColumn.
    // Usamos CascadeType.ALL para asegurar que al guardar/borrar el cine, también se maneje el detalle.
    @OneToOne(mappedBy = "cine", cascade = CascadeType.ALL)
    private DetalleCine detalle;

    // Relación OneToMany con Sala.
    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL)
    private List<Sala> salas;
}