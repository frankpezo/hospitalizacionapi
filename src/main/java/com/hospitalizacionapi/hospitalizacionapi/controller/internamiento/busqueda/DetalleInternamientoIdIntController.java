package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento.busqueda;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda.DetalleInternamientoService;

@RestController
@RequestMapping("/api")
public class DetalleInternamientoIdIntController {
	
	@Autowired
	DetalleInternamientoService service;
	
	
	@GetMapping("/detallecuentainternamientoid/{idInt}")
	public ResponseEntity<Map<String, Object>> buscarDetalleIntByIdIntApi(@PathVariable String idInt){
		  
		List<DetalleInternamientoIdIntDto> data = service.showDetalleInternamientoByIdInt(idInt);
		
		Map<String, Object> response = new HashMap<>();
		response.put("estado", "success");
		response.put("data", data);
		
		return ResponseEntity.ok(response);
	}
	
}
