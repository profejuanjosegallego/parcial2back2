package com.example.parcial2.Servicios;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.repository.DetalleCineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    private DetalleCineRepository detalleCineRepository;

    public DetalleCine guardar(DetalleCine detalleCine) {
        return detalleCineRepository.save(detalleCine);
    }
}