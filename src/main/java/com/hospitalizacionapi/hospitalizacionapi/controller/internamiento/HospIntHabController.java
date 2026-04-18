package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.HospIntHabDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.HospIntHabService;

@RestController
@RequestMapping("/api")
public class HospIntHabController {
	private final HospIntHabService service; 
	
	public HospIntHabController(HospIntHabService service) {
		this.service = service; 
	}
	
	
	@PostMapping("/registrarhospinthab")
	public ResponseEntity<Map<String, Object>> registrarHospIntHab(@RequestBody HospIntHabDto dto) {
	    Map<String, Object> response = new HashMap<>();
	    try {
	        service.guardarHospIntHab(dto);
	        response.put("estado", "success");
	        response.put("mensaje", "Se registró la habitación correctamente");
	        return ResponseEntity.ok(response);
	    } catch (Exception e) {
	        response.put("estado", "error");
	        response.put("mensaje", "Error al registrar: " + e.getMessage());
	        return ResponseEntity.status(500).body(response);
	    }
	}
}
