package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    private final IDetalleCineRepositorio detalleCineRepositorio;

    /**
     * Constructor para la inyección de dependencias.
     * Spring inyecta automáticamente la implementación de {@link IDetalleCineRepositorio}.
     *
     * @param detalleCineRepositorio El repositorio para acceder a los datos de {@link DetalleCine}.
     */
    public DetalleCineServicio(IDetalleCineRepositorio detalleCineRepositorio) {
        this.detalleCineRepositorio = detalleCineRepositorio;
    }

    /**
     * Guarda una nueva entidad {@link DetalleCine} en la base de datos o actualiza una existente.
     *
     * @param detalleCine La entidad {@link DetalleCine} a guardar o actualizar.
     * @return La entidad {@link DetalleCine} guardada.
     */
    public DetalleCine guardarDetalle(DetalleCine detalleCine) {
        return detalleCineRepositorio.save(detalleCine);
    }

}