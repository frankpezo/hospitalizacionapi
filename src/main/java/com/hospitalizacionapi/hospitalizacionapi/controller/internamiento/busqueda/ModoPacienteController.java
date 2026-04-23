package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento.busqueda;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.ModoPacienteDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda.ModoPacienteService;

@RestController
@RequestMapping("/api")
public class ModoPacienteController {

	@Autowired
	private ModoPacienteService service;
	
	 @PostMapping("/buscarintmodopaciente")
	    public ResponseEntity<Map<String, Object>> buscarModoPacienteApi(@RequestBody(required = false) Map<String, String> body) {

	        String apepat = body != null ? body.get("apepat") : null;
	        String apemat = body != null ? body.get("apemat") : null;
	        String nombres = body != null ? body.get("nombres") : null;

	        List<ModoPacienteDto> data = service.buscarInternamientoPaciente(apepat, apemat, nombres);

	        Map<String, Object> response = new HashMap<>();
	        
	        if ((apepat == null || apepat.isBlank()) &&
	                (apemat == null || apemat.isBlank()) &&
	                (nombres == null || nombres.isBlank())) {

	                response.put("estado", "message");
	                response.put("mensaje", "Ingrese al menos un dato");
	                response.put("data", Collections.emptyList());

	                return ResponseEntity.ok(response);
	            }

	        
	        //Si paciente no tiene cuenta hospitalización
	        if (data == null || data.isEmpty()) {
	            response.put("estado", "message");
	            response.put("mensaje","Paciente sin internamientos registrados");
	            response.put("data", Collections.emptyList());

	            return ResponseEntity.ok(response);
	        }
	        
	        response.put("estado", "success");
	        response.put("data", data);

	        return ResponseEntity.ok(response);
	    }
}
