package com.example.parcial2;

import com.example.parcial2.ayudas.EtipoSala;
import com.example.parcial2.dto.NuevaSalaDTO;
import com.example.parcial2.dto.NuevoCineDTO;
import com.example.parcial2.dto.NuevoDetalleDTO;
import com.example.parcial2.servicios.CineServicio;
import com.example.parcial2.servicios.DetalleCineNuevoServicio;
import com.example.parcial2.servicios.SalaServicio;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Parcial2Application {
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Parcial2Application.class, args);

		//PROFESOR.. ACA CONFIESO QUE TOCO PEDIR AYUDA A UN AMIGO IA
		//NO SUPE COMO EJECUTAR LOS INGRESOS DE DATOS
		//Obtener beans de los servicios
	CineServicio cineServicio = context.getBean(CineServicio.class);
	DetalleCineNuevoServicio detalleServicio = context.getBean(DetalleCineNuevoServicio.class);
	SalaServicio salaServicio = context.getBean(SalaServicio.class);
	//crear y guardar un cine
		NuevoCineDTO nuevoCine = new NuevoCineDTO();
		nuevoCine.setNombre("Procinal");
		nuevoCine.setNit("12345-9");
	//Guardar y obtener el ID generado
		Long cineId = cineServicio.crearCineYRetornarId(nuevoCine);
		System.out.println("Cine guardado con ID"+ cineId);
	//Crear y guardar detalle cine
		NuevoDetalleDTO nuevoDetalle = new NuevoDetalleDTO();
		nuevoDetalle.setDireccion("Mayorca C.C");
		nuevoDetalle.setCiudad("Sabaneta");
		nuevoDetalle.setTelefono("3012345697");
		nuevoDetalle.setCineId(cineId);
		String resultadoDetalle = detalleServicio.guardarDetalle(nuevoDetalle);
		System.out.println(resultadoDetalle);
	//Crear y guardar detalle Sala
		NuevaSalaDTO nuevaSala = new NuevaSalaDTO();
		nuevaSala.setNombre("Sala 1");
		nuevaSala.setCapacidad(150);
		nuevaSala.setTipo(EtipoSala.IMAX);
		nuevaSala.setCineId(cineId);
		String resultadoSala = salaServicio.guardarSala(nuevaSala);
		System.out.println(resultadoSala);
    }
}