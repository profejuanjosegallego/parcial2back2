package com.example.parcial2.mapper;

import com.example.parcial2.dto.SalaDTO;
import com.example.parcial2.entidades.Sala;

public class SalaMapper {

    public static SalaDTO convertirASalaDTO(Sala sala) {
        return new SalaDTO(sala.getTipo(), sala.getCapacidad());
    }

    public static Sala convertirASala(SalaDTO dto) {
        Sala sala = new Sala();
        sala.setTipo(dto.getTipo());
        sala.setCapacidad(dto.getCapacidad());
        return sala;
    }
}
