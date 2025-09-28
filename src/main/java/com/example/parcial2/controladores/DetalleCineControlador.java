package com.example.parcial2.controladores;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.servicios.DetalleCineServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/detalles_cine")
public class DetalleCineControlador {

    @Autowired
    DetalleCineServicio servicio;

    @PostMapping
    public ResponseEntity<?>activarPeticionGuardar(@RequestBody DetalleCine datos){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.guardarDetalleCine(datos));
        }catch (Exception error){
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
                    .body(this.servicio.buscartodosLosDetalles());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/{ciudad}")
    public ResponseEntity<?> activarPeticionBuscarPorCiudad(@PathVariable String ciudad){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarCinePorCiudad(ciudad));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/{direccion}")
    public ResponseEntity<?> activarPeticionBuscarPorDireccion(@PathVariable String direccion){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarCinePorDireccion(direccion));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }




}
