package com.example.parcial2.servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorio.IRepositorioDetalleCine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    private final IRepositorioDetalleCine detalleCineRepositorio;

    @Autowired
    public DetalleCineServicio(IRepositorioDetalleCine detalleCineRepositorio) {
        this.detalleCineRepositorio = detalleCineRepositorio;
    }

    public DetalleCine guardar(DetalleCine detalle) {
        return detalleCineRepositorio.save(detalle);
    }
}
