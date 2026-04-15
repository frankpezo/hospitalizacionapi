package com.hospitalizacionapi.hospitalizacionapi.controller.patronservicio;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.service.patronservicio.PatronServicioService;
import com.hospitalizacionapi.hospitalizacionapi.dto.patronservicio.PatronServicioDto;


@RestController
@RequestMapping("/api")
public class PatronServicioController {
	 
	@Autowired
	private PatronServicioService service; 
	
	@GetMapping("/tipohabitacioninternamiento")
	public Map<String, Object>listar(){
			List<PatronServicioDto> data = service.listaTipoHabitacionService(); 
			Map<String, Object> response = new HashMap<>(); 
			
			response.put("estado", "success");
			response.put("data", data);
			
			return response; 
	}
	
}
