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

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleDiagnosticosIntDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda.DetalleDiagnosticoIntService;


@RestController
@RequestMapping("/api")
public class DetalleDiagnosticoIntController {
	
	@Autowired
	DetalleDiagnosticoIntService service; 
	
	
	@GetMapping("/detallediagnosticoint/{idInt}")
	public ResponseEntity<Map<String, Object>> buscarDetalleDiagnosticoByIdInt(@PathVariable String idInt){
		List<DetalleDiagnosticosIntDto> data = service.showDetalleDiagnosticoByIdInt(idInt);
		
		Map<String, Object> response = new HashMap<>();
		response.put("estado", "success");
		response.put("data", data);
		
		return ResponseEntity.ok(response);
		
	}
}
