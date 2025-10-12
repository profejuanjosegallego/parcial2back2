package com.example.parcial2.controller;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.dto.ApiResponse;
import com.example.parcial2.exceptions.ServiceException;
import com.example.parcial2.services.CineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cines")
public class CineController {

    private final CineService cineService;

    public CineController(CineService cineService) {
        this.cineService = cineService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@RequestBody Cine cine) {
        CineDTO dto = cineService.save(cine);
        ApiResponse resp = new ApiResponse(true, "Cine guardado correctamente", dto);
        return ResponseEntity.ok(resp);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> list() {
        List<CineDTO> list = cineService.findAll().stream()
                .map(c -> CineDTO.builderFrom(c))
                .collect(Collectors.toList());
        ApiResponse resp = new ApiResponse(true, "Cines listados correctamente", list);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        CineDTO dto = cineService.findById(id);
        ApiResponse resp = new ApiResponse(true, "Cine encontrado", dto);
        return ResponseEntity.ok(resp);
    }
}
