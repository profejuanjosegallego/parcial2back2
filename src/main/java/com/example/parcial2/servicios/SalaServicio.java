package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    private final ISalaRepositorio salaRepositorio;

    /**
     * Constructor para la inyección de dependencias.
     * Spring inyecta automáticamente la implementación de {@link ISalaRepositorio}.
     *
     * @param salaRepositorio El repositorio para acceder a los datos de {@link Sala}.
     */
    public SalaServicio(ISalaRepositorio salaRepositorio) {
        this.salaRepositorio = salaRepositorio;
    }

    /**
     * Guarda una nueva entidad {@link Sala} en la base de datos o actualiza una existente.
     *
     * @param sala La entidad {@link Sala} a guardar o actualizar.
     * @return La entidad {@link Sala} guardada.
     */
    public Sala guardarSala(Sala sala) {
        return salaRepositorio.save(sala);
    }

}