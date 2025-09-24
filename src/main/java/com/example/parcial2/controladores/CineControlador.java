package com.example.parcial2.controladores;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.servicios.CineServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cines")
public class CineControlador {

    @Autowired
    CineServicio cineServicio;

    @PostMapping
    public ResponseEntity<?> crearCine(@RequestBody Cine datosCine) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(cineServicio.guardarCine(datosCine));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(MensajesError.ERROR_API.getDescripcion() + e.getMessage());
        }
    }
}
