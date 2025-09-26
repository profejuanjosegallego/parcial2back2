package com.example.parcial2.Servicios;

import com.example.parcial2.Sala;
import com.example.parcial2.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    private SalaRepository salaRepository;

    /**
     * Guarda un nuevo objeto Sala en la base de datos.
     * @param sala El objeto Sala a guardar.
     * @return El objeto Sala persistido.
     */
    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }
}
