package com.example.parcial2.services;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.exceptions.ServiceException;
import com.example.parcial2.repositories.DetalleCineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import jakarta.persistence.EntityNotFoundException;

@Service
public class DetalleCineService {

    private final DetalleCineRepository detalleRepo;

    public DetalleCineService(DetalleCineRepository detalleRepo) {
        this.detalleRepo = detalleRepo;
    }

    @Transactional
    public DetalleCine save(DetalleCine detalle) {
        try {
            if (detalle.getTelefono() == null || detalle.getTelefono().isBlank()) {
                throw new ServiceException("Teléfono no puede ser vacío");
            }
            return detalleRepo.save(detalle);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            throw new ServiceException("Error guardando DetalleCine", e);
        }
    }

    public List<DetalleCine> findAll() {
        return detalleRepo.findAll();
    }

    public DetalleCine findById(Long id) {
        return detalleRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Detalle de cine no encontrado"));
    }
}
