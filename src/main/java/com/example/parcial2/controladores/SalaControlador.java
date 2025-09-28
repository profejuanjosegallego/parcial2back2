package com.example.parcial2.controladores;

import com.example.parcial2.ayudas.Tipo;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.servicios.SalaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/salas")
public class SalaControlador {

    @Autowired
    SalaServicio servicio;

    @PostMapping
    public ResponseEntity<?>activarPeticionGuardar(@RequestBody Sala datos){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.guardarSala(datos));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?>activarPeticionBuscarTodos(){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarTodasLasSalas());
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<?>activarPeticionBuscarPorTipo(@PathVariable Tipo tipo){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarporTipoSala(tipo));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/capacidad/{capacidad}")
    public ResponseEntity<?>activarPeticionBuscarPorCapacidad(@PathVariable Integer capacidad){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarCapacidad(capacidad));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

}
