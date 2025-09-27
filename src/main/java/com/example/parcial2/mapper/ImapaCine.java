package com.example.parcial2.mapper;
import com.example.parcial2.dto.CineDTO;
import com.example.parcial2.models.Cine;
import org.mapstruct.MapMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import javax.xml.transform.Source;
import java.lang.annotation.Target;

@Mapper (componentModel = "spring")
public interface ImapaCine {

    @Mapping(source = "nombre", target ="nombre")
    @Mapping(source = "nit", target = "nit")
    CineDTO convertitr (Cine cine);


}
