package com.hospitalizacionapi.hospitalizacionapi.controller.medicos;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.medicos.MedicoDto;
import com.hospitalizacionapi.hospitalizacionapi.service.medicos.MedicoService;

@RestController
@RequestMapping("/api")
public class MedicoController {
	@Autowired
	private MedicoService service;
	
	@GetMapping("/medicos")
	public Map<String, Object> listar(){
		List<MedicoDto> data = service.listaMedicosService();
		Map<String, Object> response = new HashMap<>();
		response.put("estado", "success");
		response.put("data", data);
		
		return response;
	}
}
