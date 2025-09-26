package com.example.parcial2.Servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.repository.CineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private CineRepository cineRepository;

    /**
     * Guarda un nuevo objeto Cine en la base de datos.
     * @param cine El objeto Cine a guardar.
     * @return El objeto Cine persistido, con su ID asignado.
     */
    public Cine guardar(Cine cine) {
        // Aquí podrías agregar validaciones antes de guardar
        return cineRepository.save(cine);
    }
}