package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternoResponsableDto;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.HospitalizacionInternoResponsableService;

@RestController
@RequestMapping("/api")
public class HospitalizacionInternoResponsableController {
	
		@Autowired
		private HospitalizacionInternoResponsableService service; 
		
		@PostMapping("/registerhopsintresponsable")
		public ResponseEntity<Map<String, Object>> registrarHospiIntResponsable(@RequestBody HospitalizacionInternoResponsableDto dto){
			Map<String, Object> response = new HashMap<>();
			
			try {
				service.guardar(dto);
				response.put("estado", "success");
				//response.put("mensaje", "Se registró segundo formulario");
				return ResponseEntity.ok(response);
			}catch(Exception e) {
				response.put("estado", "error");
				response.put("mensaje", "Error al registrar" + e.getMessage());
				return ResponseEntity.status(500).body(response);
			}
		}
}
