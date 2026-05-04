package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento.edicion;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion.UpdateInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.edicion.UpdateInternamientoIntService;

@RestController
@RequestMapping("/api")
public class UpdateInternamientoIdIntController {

	@Autowired
	private UpdateInternamientoIntService service; 
	
	@PutMapping("/updateInternamientoinfo")
	public ResponseEntity<Map<String, String>> actualizarInternamiento(@RequestBody UpdateInternamientoIdIntDto dto){
		Map<String, String> response = new HashMap<>();
		
		try {
			service.actualizarInternamiento(dto);
			
			 response.put("estado", "success");
	         response.put("mensaje", "Se actualizó internamiento");
	         return ResponseEntity.ok(response);
	         
		}catch(Exception e) {
			response.put("estado", "error");
            response.put("mensaje", "No se pudo actualizar internamiento: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
		}
	}
}
