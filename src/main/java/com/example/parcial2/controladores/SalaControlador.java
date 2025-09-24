package com.example.parcial2.controladores;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.servicios.SalaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salas")
public class SalaControlador {

    @Autowired
    SalaServicio salaServicio;

    @PostMapping
    public ResponseEntity<?> crearSala(@RequestBody Sala datosSala) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(salaServicio.guardarSala(datosSala));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(MensajesError.ERROR_API.getDescripcion() + e.getMessage());
        }
    }
}
