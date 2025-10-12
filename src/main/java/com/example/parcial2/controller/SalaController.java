package com.example.parcial2.controller;

import com.example.parcial2.Sala;
import com.example.parcial2.dto.ApiResponse;
import com.example.parcial2.services.SalaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@RequestBody Sala sala) {
        Sala saved = salaService.save(sala);
        ApiResponse resp = new ApiResponse(true, "Sala guardada correctamente", saved);
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> list() {
        List<Sala> all = salaService.findAll();
        ApiResponse resp = new ApiResponse(true, "Salas listadas correctamente", all);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        Sala s = salaService.findById(id);
        ApiResponse resp = new ApiResponse(true, "Sala encontrada", s);
        return ResponseEntity.ok(resp);
    }
}
