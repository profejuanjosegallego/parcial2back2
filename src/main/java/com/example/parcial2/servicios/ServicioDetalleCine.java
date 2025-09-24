package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.ErrorMsg;
import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.iRepoDetalleCine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioDetalleCine {
    @Autowired
    iRepoDetalleCine repo;

    public DetalleCine GuardarDetalleCine(DetalleCine infoDetalleCine) throws Exception {
        try {
            return this.repo.save(infoDetalleCine);
        } catch (Exception err) {
            throw new Exception(ErrorMsg.ERROR_GENERAL_DETALLE_MSG.getDesc() + err.getMessage());
        }
    }
}
