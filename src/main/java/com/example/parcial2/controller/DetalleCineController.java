package com.example.parcial2.controller;

import com.example.parcial2.model.DetalleCine;
import com.example.parcial2.services.DetalleCineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/detalles")
public class DetalleCineController {

    private final DetalleCineService detalleCineService;

    public DetalleCineController(DetalleCineService detalleCineService) {
        this.detalleCineService = detalleCineService;
    }

    @GetMapping
    public List<DetalleCine> getAllDetalles() {
        return detalleCineService.getAllDetalles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleCine> getDetalleById(@PathVariable Long id) {
        Optional<DetalleCine> detalle = detalleCineService.getDetalleById(id);
        return detalle.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/ciudad/{ciudad}")
    public DetalleCine getDetalleByCiudad(@PathVariable String ciudad) {
        return detalleCineService.getDetalleByCiudad(ciudad);
    }

    @PostMapping
    public DetalleCine createDetalle(@RequestBody DetalleCine detalleCine) {
        return detalleCineService.saveDetalle(detalleCine);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleCine> updateDetalle(@PathVariable Long id, @RequestBody DetalleCine detalleRequest) {
        return detalleCineService.getDetalleById(id)
                .map(detalle -> {
                    detalle.setDireccion(detalleRequest.getDireccion());
                    detalle.setCiudad(detalleRequest.getCiudad());
                    detalle.setTelefono(detalleRequest.getTelefono());
                    return ResponseEntity.ok(detalleCineService.saveDetalle(detalle));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetalle(@PathVariable Long id) {
        detalleCineService.deleteDetalle(id);
        return ResponseEntity.noContent().build();
    }
}
