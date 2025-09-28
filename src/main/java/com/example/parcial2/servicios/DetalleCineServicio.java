package com.example.parcial2.servicios;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.repositorios.DetalleCineRepositorio;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    private final DetalleCineRepositorio repositorio;

    public DetalleCineServicio(DetalleCineRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public DetalleCine guardarDetalle(DetalleCine detalle) throws Exception {
        try {
            return repositorio.save(detalle);
        } catch (Exception e) {
            throw new Exception("Error al guardar el detalle del cine: " + e.getMessage());
        }
    }
}
