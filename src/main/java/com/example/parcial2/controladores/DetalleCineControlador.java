package com.example.parcial2.controladores;

import com.example.parcial2.ayudas.MensajesError;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.servicios.DetalleCineServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/detalles-cines")
public class DetalleCineControlador {

    @Autowired
    DetalleCineServicio detalleCineServicio;

    @PostMapping
    public ResponseEntity<?> crearDetalleCine(@RequestBody DetalleCine datosDetalleCine) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(detalleCineServicio.guardarDetalleCine(datosDetalleCine));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(MensajesError.ERROR_API.getDescripcion() + e.getMessage());
        }
    }
}


