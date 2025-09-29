package com.example.parcial2.servicios;

import com.example.parcial2.entidades.DetalleCine;
import com.example.parcial2.repositorios.DetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    private DetalleCineRepositorio detalleCineRepositorio;

    public DetalleCine guardar(DetalleCine detalleCine) {
        return detalleCineRepositorio.save(detalleCine);
    }
}
