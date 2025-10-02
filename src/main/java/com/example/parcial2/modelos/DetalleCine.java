package com.example.parcial2.modelos;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="direccion", nullable = false)
    private String direccion;

    @Column(name="ciudad", nullable = false)
    private String ciudad;

    @Column(name="telefono", nullable = false, unique = true)
    private Integer telefono;

    @OneToOne
    @JoinColumn(name = "cine_id", nullable = false, unique = true)
    @JsonBackReference(value = "cine-detalle")
    private Cine cine;

    public DetalleCine() {}

    public DetalleCine(Long id, String direccion, String ciudad, Integer telefono) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public Integer getTelefono() { return telefono; }
    public void setTelefono(Integer telefono) { this.telefono = telefono; }

    public Cine getCine() { return cine; }
    public void setCine(Cine cine) { this.cine = cine; }
}
