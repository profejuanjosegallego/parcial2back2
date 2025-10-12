package com.example.parcial2.controller;

import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.ApiResponse;
import com.example.parcial2.services.DetalleCineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-cines")
public class DetalleCineController {

    private final DetalleCineService detalleService;

    public DetalleCineController(DetalleCineService detalleService) {
        this.detalleService = detalleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@RequestBody DetalleCine detalle) {
        DetalleCine saved = detalleService.save(detalle);
        ApiResponse resp = new ApiResponse(true, "Detalle de cine guardado correctamente", saved);
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> list() {
        List<DetalleCine> all = detalleService.findAll();
        ApiResponse resp = new ApiResponse(true, "Detalles listados correctamente", all);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        DetalleCine d = detalleService.findById(id);
        ApiResponse resp = new ApiResponse(true, "Detalle de cine encontrado", d);
        return ResponseEntity.ok(resp);
    }
}
