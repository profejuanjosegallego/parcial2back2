package com.example.parcial2.servicios;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.repositorios.DetalleCineRepository;
import org.springframework.stereotype.Service;

@Service

public class DetalleCineServicios {
    private final DetalleCineRepository detalleCineRepository;

    public DetalleCineServicios(DetalleCineRepository detalleCineRepository) {
        this.detalleCineRepository = detalleCineRepository;
    }

    public DetalleCine guardar(DetalleCine detalleCine) {
        return detalleCineRepository.save(detalleCine);
    }
}
