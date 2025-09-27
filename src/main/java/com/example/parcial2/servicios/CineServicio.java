package com.example.parcial2.servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import com.example.parcial2.modelos.mapas.IMapaCine;
import com.example.parcial2.repositorios.IcineRepo;
import com.example.parcial2.repositorios.IdetalleCineRepo;
import com.example.parcial2.repositorios.IsalaRepo;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.modelos.Sala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class CineServicio {
    @Autowired
    private IcineRepo cineRepo;

    @Autowired
    private IdetalleCineRepo detalleRepo;

    @Autowired
    private IsalaRepo salaRepo;

    @Autowired
    private IMapaCine mapa;

    @Transactional
    public CineDTO guardarCineConDetallesYCursos(Cine cine)throws Exception{
        try {
            Cine cineGuardado = cineRepo.save(cine);
            return mapa.convertir_a_dto(cineGuardado);
        }catch (Exception error){
            throw new Exception("Error" + error.getMessage());
        }
    }

    public List<CineDTO> listarCines() {
        List<Cine> lista = cineRepo.findAll();
        return mapa.convertirListaADto(lista);
    }
}
