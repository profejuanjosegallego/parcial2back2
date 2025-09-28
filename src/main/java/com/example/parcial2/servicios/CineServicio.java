package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    private final ICineRepositorio cineRepositorio;

    /**
     * Constructor para la inyección de dependencias.
     * Spring inyecta automáticamente la implementación de {@link ICineRepositorio}.
     *
     * @param cineRepositorio El repositorio para acceder a los datos de {@link Cine}.
     */
    public CineServicio(ICineRepositorio cineRepositorio) {
        this.cineRepositorio = cineRepositorio;
    }

    /**
     * Guarda una nueva entidad {@link Cine} en la base de datos o actualiza una existente.
     *
     * @param cine La entidad {@link Cine} a guardar o actualizar.
     * @return La entidad {@link Cine} guardada, incluyendo el ID generado si es nuevo.
     */
    public Cine guardarCine(Cine cine) {
        return cineRepositorio.save(cine);
    }
}