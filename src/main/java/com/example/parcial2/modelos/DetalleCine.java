package com.example.parcial2.modelos;

import com.example.parcial2.ayudas.Ciudades;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "direccion", length = 100, nullable = false, unique = false)
    private String direccion;

    @Column(name = "ciudad", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private Ciudades ciudad;

    @Column(name = "telefono", length = 15, nullable = false, unique = true)
    private String telefono;

    @OneToOne
    @JoinColumn(name = "cine_id", referencedColumnName = "id", nullable = false, unique = true)
    @JsonManagedReference(value = "relacioncinedetallecine")
    private Cine cine;

    public DetalleCine() {
    }

    public DetalleCine(Integer id, String direccion, Ciudades ciudad, String telefono, Cine cine) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.cine = cine;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Ciudades getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudades ciudad) {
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
