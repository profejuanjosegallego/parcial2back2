package com.example.parcial2.service;

import org.springframework.stereotype.Service;
import com.example.parcial2.repository.SalaRepository;
import com.example.parcial2.Sala;

@Service
public class SalaService {

    private final SalaRepository repo;

    public SalaService(SalaRepository repo) {
        this.repo = repo;
    }

    public Sala save(Sala sala) {
        return repo.save(sala);
    }
}
