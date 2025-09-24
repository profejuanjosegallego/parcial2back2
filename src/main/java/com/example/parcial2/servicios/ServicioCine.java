package com.example.parcial2.servicios;

import com.example.parcial2.ayudas.ErrorMsg;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.iRepoCine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioCine {
    @Autowired
    iRepoCine repo;

    public Cine GuardarCine(Cine infoCine) throws Exception {
        try {
            return this.repo.save(infoCine);
        } catch (Exception err) {
            throw new Exception(ErrorMsg.ERROR_GENERAL_CINE_MSG.getDesc() + err.getMessage());
        }
    }
}
