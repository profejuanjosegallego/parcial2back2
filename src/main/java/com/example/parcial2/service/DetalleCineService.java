package com.example.parcial2.service;

import com.example.parcial2.models.DetalleCine;
import com.example.parcial2.repository.DetalleCineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineService {

    @Autowired
    private DetalleCineRepository detalleCineRepository;

    /**
     * Guarda un detalle de cine en la base de datos
     * @param detalleCine El detalle de cine a guardar
     * @return El detalle de cine guardado con el ID asignado
     */
    public DetalleCine guardar(DetalleCine detalleCine) {
        return detalleCineRepository.save(detalleCine);
    }
}