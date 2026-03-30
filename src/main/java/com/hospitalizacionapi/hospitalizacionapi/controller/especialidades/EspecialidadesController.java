package com.hospitalizacionapi.hospitalizacionapi.controller.especialidades;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.especialidades.EspecialidadesDto;
import com.hospitalizacionapi.hospitalizacionapi.service.especialidades.EspecialidadesService;

@RestController
@RequestMapping("/api")
public class EspecialidadesController {
	@Autowired
	private EspecialidadesService service;
	
	@GetMapping("/especialidades")
	public Map<String, Object> listar() {
	    List<EspecialidadesDto> data = service.listaEspecialidadesService();
	    Map<String, Object> response = new HashMap<>();
	    response.put("estado", "success");
	    response.put("data", data);
	    return response;
	}
}
