package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.NuevoDetalleDTO;
import com.example.parcial2.mapper.DetalleCineMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DetalleCineNuevoServicio {
    @Autowired
    private IDetalleCineRepositorio detalleCineRepositorio;
    @Autowired
    private ICineRepositorio cineRepositorio;
    @Autowired
    private DetalleCineMapper detalleCineMapper;
    public String guardarDetalle(NuevoDetalleDTO nuevoDetalleDTO){
        try {
            DetalleCine detalleCine = detalleCineMapper.nuevodetalleCineDtoAdetalleCine(nuevoDetalleDTO);
            Optional<Cine> cineOptional = cineRepositorio.findById(nuevoDetalleDTO.getCineId());
            if (cineOptional.isPresent()){
                detalleCine.setCine(cineOptional.get());
                detalleCineRepositorio.save(detalleCine);
                return "Detalle de cine guardado correctamente";
            }else{
                return "NO se encontro un cine con ID" + nuevoDetalleDTO.getCineId();
            }
        }catch (Exception error){
            return "Error al guardar el detalle del cine: "+ error.getMessage();
        }
    }

}
