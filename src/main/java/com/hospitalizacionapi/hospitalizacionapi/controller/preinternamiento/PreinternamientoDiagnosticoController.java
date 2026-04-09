package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.preinternamientoDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.PreinternamientoDiagnosticoService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class PreinternamientoDiagnosticoController {
	

	private final PreinternamientoDiagnosticoService service; 
	
	public PreinternamientoDiagnosticoController(PreinternamientoDiagnosticoService service) {
			this.service = service; 
	}
	
	
	   @PostMapping("/preinternamientodiagnostico")
	    public ResponseEntity<Map<String, Object>> guardar(
	            @RequestBody preinternamientoDiagnosticoDto request,
	            HttpSession session) {

	        Map<String, Object> response = new HashMap<>();

	        try {
	            PreinternamientoDiagnosticoEntity guardado = service.guardarDiagnostico(request);

	            response.put("estado", "success");
	            response.put("mensaje", "Se registró diagnóstico correctamente");
	            response.put("idInt", guardado.getIdInt());
	            response.put("idDiag", guardado.getIdDiag());

	            return ResponseEntity.ok(response);

	        } catch (IllegalArgumentException e) {
	            response.put("estado", "error");
	            response.put("mensaje", e.getMessage());
	            return ResponseEntity.badRequest().body(response);

	        } catch (Exception e) {
	            response.put("estado", "error");
	            response.put("mensaje", "Error al registrar: " + e.getMessage());
	            return ResponseEntity.status(500).body(response);
	        }
	    }
	
	
}
