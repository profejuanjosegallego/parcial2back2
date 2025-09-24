package com.example.parcial2.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Este campo es obligatorio")
    @Column(name = "direccion", nullable = false, unique = false)
    private String direccion;

    @NotNull(message = "Este campo es obligatorio")
    @Column(name = "ciudad", nullable = false, unique = false)
    private String ciudad;

    @NotNull(message = "Este campo es obligatorio")
    @Column(name = "telefono", nullable = false, unique = false)
    private String telefono;

    //Relacion entre cine y detalle
    @OneToOne
    @JsonManagedReference(value = "relacioncinedetalle")
    @JoinColumn(name = "fk_cine", referencedColumnName = "id")
    private Cine cine;

    public DetalleCine(){

    }

    public DetalleCine(Long id, String direccion, String ciudad, String telefono) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }
}
