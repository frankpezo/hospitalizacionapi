package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.FinalizarPreinternamientoRequest;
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
	
	    @GetMapping("/verpreintodiagnostico/{idInt}")
	    public ResponseEntity<Map<String, Object>> verPreinternamientoDiagnostico(
	            @PathVariable String idInt) {

	        Map<String, Object> response = new HashMap<>();

	        try {
	            if (idInt == null || idInt.isBlank()) {
	                throw new IllegalArgumentException("Debe enviar idInt");
	            }

	            var lista = service.verPreinternamientoDiagnostico(idInt);

	            response.put("estado", "success");
	            response.put("total", lista.size());
	            response.put("diagnosticos", lista);

	            return ResponseEntity.ok(response);

	        } catch (IllegalArgumentException e) {
	            response.put("estado", "error");
	            response.put("mensaje", e.getMessage());
	            return ResponseEntity.badRequest().body(response);

	        } catch (Exception e) {
	            response.put("estado", "error");
	            response.put("mensaje", "Error al obtener diagnósticos: " + e.getMessage());
	            return ResponseEntity.status(500).body(response);
	        }
	    }
	    
	    //Finalizar el preinternamiento
	    @PostMapping("/finalizarpreinternamiento")
	    public ResponseEntity<Map<String, Object>> finalizarPreinternamiento(
	            @RequestBody FinalizarPreinternamientoRequest request) {

	        Map<String, Object> response = new HashMap<>();

	        try {
	            boolean ok = service.finalizarPreinternamiento(
	                    request.getIdInt(),
	                    request.getIdCtacte()
	            );

	            if (!ok) {
	                throw new IllegalArgumentException("No se pudo finalizar el pre internamiento");
	            }

	            response.put("estado", "success");
	            response.put("mensaje", "Pre internamiento finalizado correctamente");
	            return ResponseEntity.ok(response);

	        } catch (IllegalArgumentException e) {
	            response.put("estado", "error");
	            response.put("mensaje", e.getMessage());
	            return ResponseEntity.badRequest().body(response);

	        } catch (Exception e) {
	            response.put("estado", "error");
	            response.put("mensaje", "Error al finalizar: " + e.getMessage());
	            return ResponseEntity.status(500).body(response);
	        }
	    }
	    
	    //ELIMINAR ELEMENTO DE LA TABLA DIAGNÓSTICO
	    @DeleteMapping("/eliminarpreintdiagnostico/{idInt}/{idDiag}")
	    public ResponseEntity<Map<String, Object>> eliminarDiagnostico(
	    @PathVariable String idInt,
	    @PathVariable String idDiag) {

	    Map<String, Object> response = new HashMap<>();

	    try {
	    int filas = service.eliminarDiagnostico(idInt, idDiag);

	    if (filas <= 0) {
	    throw new IllegalArgumentException("No se encontró diagnóstico para eliminar");
	    }

	    response.put("estado", "success");
	    response.put("mensaje", "Diagnóstico eliminado correctamente");
	    return ResponseEntity.ok(response);

	    } catch (IllegalArgumentException e) {
	    response.put("estado", "error");
	    response.put("mensaje", e.getMessage());
	    return ResponseEntity.badRequest().body(response);

	    } catch (Exception e) {
	    response.put("estado", "error");
	    response.put("mensaje", "Error al eliminar diagnóstico: " + e.getMessage());
	    return ResponseEntity.status(500).body(response);
	    }
	    }
	
}
