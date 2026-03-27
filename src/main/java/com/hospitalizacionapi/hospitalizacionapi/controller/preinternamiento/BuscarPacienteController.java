package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.BuscarPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaResponse;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.BuscarPacienteService;

@RestController
@RequestMapping("/api")
public class BuscarPacienteController {
	@Autowired 
	private  BuscarPacienteService buscarPacienteService;
	
	@PostMapping("/buscarpaciente")
	public DetalleCuentaResponse buscarPaciente(@RequestBody BuscarPacienteRequest request) {
		return buscarPacienteService.buscar(request);
	}
	
	
}
