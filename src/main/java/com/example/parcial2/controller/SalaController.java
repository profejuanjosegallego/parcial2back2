package com.example.parcial2.controller;

import com.example.parcial2.dto.SalaCreateDTO;
import com.example.parcial2.dto.SalaResponseDTO;
import com.example.parcial2.service.SalaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/salas")
@RequiredArgsConstructor //provee el constructor
public class SalaController {

    @Autowired
    private final SalaService salaService;

    // profe a pesar de que el servicio lanza las excepciones, no desarrolle
    // un global exceptionhandler para atraparlas.
    @PostMapping
    public ResponseEntity<SalaResponseDTO> createSala(@RequestBody SalaCreateDTO salaCreateDTO) {
        SalaResponseDTO  salaResponseDTO = salaService.createSala(salaCreateDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED) //mandamos codigo 201 para indicar que se creó
                .body(salaResponseDTO);
    }
}
