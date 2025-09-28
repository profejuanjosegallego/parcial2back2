package com.example.parcial2.controller;

import com.example.parcial2.model.Cine;
import com.example.parcial2.services.CineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cines")
public class CineController {

    private final CineService cineService;

    public CineController(CineService cineService) {
        this.cineService = cineService;
    }

    @GetMapping
    public List<Cine> getAllCines() {
        return cineService.getAllCines();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cine> getCineById(@PathVariable Long id) {
        Optional<Cine> cine = cineService.getCineById(id);
        return cine.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Cine createCine(@RequestBody Cine cine) {
        return cineService.saveCine(cine);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cine> updateCine(@PathVariable Long id, @RequestBody Cine cineDetails) {
        return cineService.getCineById(id)
                .map(cine -> {
                    cine.setNombre(cineDetails.getNombre());
                    cine.setNit(cineDetails.getNit());
                    return ResponseEntity.ok(cineService.saveCine(cine));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCine(@PathVariable Long id) {
        cineService.deleteCine(id);
        return ResponseEntity.noContent().build();
    }
}
