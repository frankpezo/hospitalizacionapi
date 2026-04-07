package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.PreinternamientoDetalleRequest;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.PreInternamientoDetalleService;

@RestController
@RequestMapping("/api")
public class PreInternamientoDetalleController {
	
		private final PreInternamientoDetalleService service; 
		
		public PreInternamientoDetalleController(PreInternamientoDetalleService service) {
				this.service = service; 
		}
		
		
		@PostMapping("/preinternamientodetalle")
		public ResponseEntity<Map<String, Object>> obtenerDetalle(
	            @RequestBody PreinternamientoDetalleRequest request) {

	        Map<String, Object> response = new HashMap<>();

	        try {
	            if (request == null || request.getIdInt() == null || request.getIdInt().isBlank()) {
	                throw new IllegalArgumentException("Debe enviar idInt");
	            }

	            var detalle = service.obtenerPorIdInt(request.getIdInt());
	            response.put("estado", "success");
	            response.put("detalle", detalle);
	            return ResponseEntity.ok(response);

	        } catch (IllegalArgumentException e) {
	            response.put("estado", "error");
	            response.put("mensaje", e.getMessage());
	            return ResponseEntity.badRequest().body(response);

	        } catch (Exception e) {
	            response.put("estado", "error");
	            response.put("mensaje", "Error al obtener detalle: " + e.getMessage());
	            return ResponseEntity.status(500).body(response);
	        }
	    }
		
}
