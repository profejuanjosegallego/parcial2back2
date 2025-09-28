package com.example.parcial2.services;

import com.example.parcial2.model.DetalleCine;
import com.example.parcial2.repository.DetalleCineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class DetalleCineService {

    private final DetalleCineRepository detalleCineRepository;

    public DetalleCineService(DetalleCineRepository detalleCineRepository) {
        this.detalleCineRepository = detalleCineRepository;
    }

    public List<DetalleCine> getAllDetalles() {
        return detalleCineRepository.findAll();
    }

    public Optional<DetalleCine> getDetalleById(Long id) {
        return detalleCineRepository.findById(id);
    }

    public DetalleCine getDetalleByCiudad(String ciudad) {
        return detalleCineRepository.findByCiudad(ciudad);
    }

    public DetalleCine saveDetalle(DetalleCine detalleCine) {
        return detalleCineRepository.save(detalleCine);
    }

    public void deleteDetalle(Long id) {
        detalleCineRepository.deleteById(id);
    }
}
