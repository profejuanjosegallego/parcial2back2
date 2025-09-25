package com.example.parcial2.service;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.repository.DetalleCineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineService {

    private final DetalleCineRepository detalleCineRepository;

    @Autowired
    public DetalleCineService(DetalleCineRepository detalleCineRepository) {
        this.detalleCineRepository = detalleCineRepository;
    }

    public DetalleCine guardarDetalleCine(DetalleCine detalleCine) {

        return detalleCineRepository.save(detalleCine);
    }
}



