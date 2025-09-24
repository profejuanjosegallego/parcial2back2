package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.ErrorMsg;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import com.example.parcial2.modelos.mapas.iMapaSala;
import com.example.parcial2.repositorios.iRepoSala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioSala {

    @Autowired
    iRepoSala repo;

    @Autowired
    iMapaSala mapa;

    public SalaDTO GuardarSala(Sala infoSala) throws Exception{
        try {
            return mapa.ConvertirDTO(repo.save(infoSala));
        } catch (Exception err) {
            throw new Exception(ErrorMsg.ERROR_GENERAL_SALA_MSG.getDesc() + err.getMessage());
        }
    }
}
