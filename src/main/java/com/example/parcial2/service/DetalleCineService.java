package com.example.parcial2.service;

import org.springframework.stereotype.Service;
import com.example.parcial2.repository.DetalleCineRepository;
import com.example.parcial2.DetalleCine;

@Service
public class DetalleCineService {

    private final DetalleCineRepository repo;

    public DetalleCineService(DetalleCineRepository repo) {
        this.repo = repo;
    }

    public DetalleCine save(DetalleCine detalle) {
        return repo.save(detalle);
    }
}
