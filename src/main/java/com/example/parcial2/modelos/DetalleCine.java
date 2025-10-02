package com.example.parcial2.modelos;
import com.example.parcial2.ayudas.Ciudad;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "detalles_cine")
public class DetalleCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "direccion", nullable = false, unique = false)
    private String direccion;

    @Column(name = "ciudad", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private Ciudad ciudad;

    @Column(name = "telefono", nullable = false, unique = false)
    private Number telefono;

    @OneToOne
    @JoinColumn(name = "fk_cine", referencedColumnName = "id")
    @JsonManagedReference(value = "relaciondetallecineacine")
    private Cine cine;

    public DetalleCine() {
    }

    public DetalleCine(Integer id, String direccion, Ciudad ciudad, Number telefono, Cine cine) {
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

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public Number getTelefono() {
        return telefono;
    }

    public void setTelefono(Number telefono) {
        this.telefono = telefono;
    }

    public Cine getCine() {
        return cine;
    }

    public void setCine(Cine cine) {
        this.cine = cine;
    }
}
