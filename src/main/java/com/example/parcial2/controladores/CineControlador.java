package com.example.parcial2.controladores;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.servicios.CineServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Cines")
public class CineControlador {

    @Autowired
    private CineServicio servicio;

    @PostMapping
    public CineDTO guardar(@RequestBody Cine datosCine) throws Exception{
        return servicio.guardarCine(datosCine);
    }

    @GetMapping
    public List<CineDTO> listar() throws Exception{
        return servicio.buscarCines();
    }

}
