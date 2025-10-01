package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.Sala;
import com.example.parcial2.dto.NuevaSalaDTO;
import com.example.parcial2.mapper.SalaMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SalaServicio {

    @Autowired
    private ISalaRepositorio salaRepositorio;

    @Autowired
    private ICineRepositorio cineRepositorio;

    @Autowired
    private SalaMapper salaMapper;

    public String guardarSala(NuevaSalaDTO nuevaSalaDTO) {
        try {
            Sala sala = salaMapper.nuevaSalaDtoAsala(nuevaSalaDTO);

            Optional<Cine> cineOptional = cineRepositorio.findById(nuevaSalaDTO.getCineId());
            if (cineOptional.isPresent()) {
                sala.setCine(cineOptional.get());
                salaRepositorio.save(sala);
                return "Sala guardada correctamente";
            } else {
                return "No se encontró un cine con ID: " + nuevaSalaDTO.getCineId();
            }
        } catch (Exception e) {
            return "Error al guardar la sala: " + e.getMessage();
        }
    }
}

