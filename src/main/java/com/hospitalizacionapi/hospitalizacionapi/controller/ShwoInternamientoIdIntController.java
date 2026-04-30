package com.hospitalizacionapi.hospitalizacionapi.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion.ShowInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.edicion.ShowInternamientoIdIntService;

@RestController
@RequestMapping("/api")
public class ShwoInternamientoIdIntController {
	@Autowired
	private ShowInternamientoIdIntService service;
	
	
	@GetMapping("/showinforinternamiento/{idInt}")
	public ResponseEntity<Map<String, Object>> showEditInternamientoByIdIntApi(@PathVariable String idInt){
		
		 List<ShowInternamientoIdIntDto> data =  service.showEdicionInternamientoByIdInt(idInt);
		 
		 Map<String, Object> response = new HashMap<>();
		 response.put("estado", "success");
		 response.put("data", data);
		 
		 return ResponseEntity.ok(response);
	}
	
	
	
}
